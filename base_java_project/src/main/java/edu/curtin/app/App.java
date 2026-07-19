package edu.curtin.app;
import java.io.File;
import java.util.Scanner;
import java.util.logging.Logger;

public class App 
{
    protected static final Logger logger = Logger.getLogger(App.class.getName()); // Logger for the application
    protected final ProjectNode root; // Root of the project tree
    protected CriteriaSet criteriaSet = new CriteriaSet(); // Current search criteria
    protected OutputStrategy outputStrategy = new LineCountStrategy(); // Default output strategy

    public App(String rootDir) throws AppFormException 
    {
        criteriaSet.addCriterion(Criterion.defaultCriterion()); // Ensure default criterion is present
        logger.info(() -> "Initializing project scan for directory: " + rootDir);
        this.root = ProjectNodeFactory.buildTree(new File(rootDir));
        //rootDir is the path to the root directory of the project to be analyzed.
    }

    // Main application loop
    //Uses Template Method pattern to define the skeleton of the application workflow.
    public void run() 
    {
        try (Scanner scanner = new Scanner(System.in)) 
        {
            MenuHandler menuHandler = new MenuHandler(scanner);
            CriteriaManager criteriaManager = new CriteriaManager(scanner);
            OutputController outputController = new OutputController();
            boolean running = true;
            while (running) 
            {
                String choice = menuHandler.showAndGetChoice();
                switch (choice) 
                {
                    case "1":
                        try {
                            criteriaSet = criteriaManager.inputCriteria();
                            logger.info(() -> "Criteria updated");
                        } catch (AppFormException e) {
                            System.out.println("Error: " + e.getMessage());
                            logger.warning(() -> "AppFormException: " + e.getMessage());
                        }
                        break;
                    case "2":
                        outputStrategy = outputController.chooseOutputFormat(scanner);
                        logger.info(() -> "Output format set to: " + outputStrategy.getClass().getSimpleName());
                        break;
                    case "3":
                        try {
                            outputController.report(outputStrategy, root, criteriaSet);
                        } catch (AppFormException ex) {
                            System.out.println("Error: " + ex.getMessage());
                            logger.warning(() -> "AppFormException: " + ex.getMessage());
                        }
                        break;
                    case "4":
                        running = false;
                        System.out.println("Quitting application.");
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter 1, 2, 3, or 4.");
                        break;
                }
            }
        }
    }


    public static void main(String[] args) 
    {

        // Determine root directory from command line or default to current directory
        String dir;
        if (args.length > 0) 
        {
            dir = args[0];
        } else {
            dir = "."; // Default to current directory
        }

        try {
            App app = new CustomApp(dir); // Use a concrete subclass
            app.run();
        } catch (AppFormException e) {
            System.out.println("Application error: " + e.getMessage());
            Logger.getLogger(App.class.getName()).severe(() -> "AppFormException: " + e.getMessage());
        }
    }
}