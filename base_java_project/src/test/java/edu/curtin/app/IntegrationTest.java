package edu.curtin.app;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

// Integration test class to verify the overall workflow

class IntegrationTest {
    @Test
    void testFullWorkflow() throws AppFormException {
        FileNode file = new FileNode("file.txt", Arrays.asList("foo", "bar", "baz"), 0);
        DirectoryNode dir = new DirectoryNode("root", 0);
        dir.addChild(file);
        CriteriaSet set = new CriteriaSet();
        set.addCriterion(new Criterion(Criterion.Mode.INCLUDE, Criterion.Type.TEXT, "foo"));
        LineCountStrategy strategy = new LineCountStrategy();
        strategy.output(dir, set);
    }
}
