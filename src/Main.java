class Student {
    private String lastName;
    private String firstName;
    private int course;
    private long studentId;
    private String city;

    public Student(String lastName, String firstName, int course, long studentId, String city)
    {
        this.lastName = lastName;
        this.firstName = firstName;
        this.course = course;
        this.studentId = studentId;
        this.city = city;
    }

    public long getStudentId() { return studentId; }

    public void printRow()
    {
        System.out.printf("| %-12d | %-12s | %-10s | %-4d | %-15s |\n",
                studentId, lastName, firstName, course, city);
    }
}

class TreeNode
{
    Student data;
    TreeNode left;
    TreeNode right;

    public TreeNode(Student data)
    {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

class BinaryTree
{
    private TreeNode root;

    public BinaryTree()
    {
        this.root = null;
    }

    public boolean insert(Student student)
    {
        if (root == null)
        {
            root = new TreeNode(student);
            return true;
        }
        return insertRecursive(root, student);
    }

    private boolean insertRecursive(TreeNode current, Student student)
    {
        if (student.getStudentId() == current.data.getStudentId())
        {
            System.out.println("Помилка: Студент з квитком " + student.getStudentId() + " вже існує!");
            return false;
        }

        if (student.getStudentId() < current.data.getStudentId())
        {
            if (current.left == null)
            {
                current.left = new TreeNode(student);
                return true;
            }
            return insertRecursive(current.left, student);
        }
        else
        {
            if (current.right == null)
            {
                current.right = new TreeNode(student);
                return true;
            }
            return insertRecursive(current.right, student);
        }
    }

    public void printTree()
    {
        System.out.printf("| %-12s | %-12s | %-10s | %-4s | %-15s |\n", "№ Квитка", "Прізвище", "Ім'я", "Курс", "Місто");
        if (root == null)
        {
            System.out.println("Дерево порожнє");
        } else
        {
            parallelTraversal(root);
        }
    }

    private void parallelTraversal(TreeNode node)
    {
        if (node != null)
        {
            parallelTraversal(node.left);
            node.data.printRow();
            parallelTraversal(node.right);
        }
    }
}

public class Main
{
    public static void main(String[] args)
    {
        BinaryTree tree = new BinaryTree();

        System.out.println("Створення дерева та додавання елементів");

        tree.insert(new Student("Шевченко", "Тарас", 3, 5000, "Київ"));
        tree.insert(new Student("Франко", "Іван", 2, 3000, "Львів"));
        tree.insert(new Student("Українка", "Леся", 3, 7000, "Луцьк"));
        tree.insert(new Student("Коцюбинський", "Михайло", 1, 2000, "Вінниця"));
        tree.insert(new Student("Довженко", "Олександр", 4, 4000, "Чернігів"));

        tree.insert(new Student("Стус", "Василь", 3, 3000, "Донецьк"));

        System.out.println("\nВміст дерева");
        tree.printTree();
    }
}