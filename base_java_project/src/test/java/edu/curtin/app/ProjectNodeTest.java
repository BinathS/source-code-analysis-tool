package edu.curtin.app;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

// Test class for ProjectNode

class ProjectNodeTest {
    @Test
    void testFileNodeEmptyLines() {
        FileNode file = new FileNode("empty.txt", Collections.emptyList(), 0);
        assertEquals("empty.txt", file.getName());
        assertTrue(file.getLines().isEmpty());
    }

    @Test
    void testDirectoryNodeEmptyChildren() {
        DirectoryNode dir = new DirectoryNode("emptyDir", 0);
        assertEquals("emptyDir", dir.getName());
        assertTrue(dir.getChildren().isEmpty());
    }

    @Test
    void testTreeTraversal() throws AppFormException {
        FileNode file1 = new FileNode("file1.txt", Arrays.asList("foo", "bar"), 2);
        FileNode file2 = new FileNode("file2.txt", Arrays.asList("baz"), 2);
        DirectoryNode dir = new DirectoryNode("root", 0);
        dir.addChild(file1);
        dir.addChild(file2);
        CriteriaSet set = new CriteriaSet();
        set.addCriterion(new Criterion(Criterion.Mode.INCLUDE, Criterion.Type.TEXT, "foo"));
         LineCountStrategy strategy = new LineCountStrategy();
        strategy.output(dir, set);
    }
}
