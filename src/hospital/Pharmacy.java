package hospital;

// Simple BST for medicines by name
public class Pharmacy {
    private MedicineNode root;

    private static class MedicineNode {
        Medicine med;
        MedicineNode left, right;
        MedicineNode(Medicine m) { this.med = m; }
    }

    public Pharmacy() { root = null; }

    public void addMedicine(String name, int stock, double price) {
        Medicine m = new Medicine(name, stock, price);
        root = insert(root, m);
    }

    private MedicineNode insert(MedicineNode node, Medicine m) {
        if (node == null) return new MedicineNode(m);
        int cmp = m.getName().compareToIgnoreCase(node.med.getName());
        if (cmp < 0) node.left = insert(node.left, m);
        else if (cmp > 0) node.right = insert(node.right, m);
        else node.med.setStock(node.med.getStock() + m.getStock()); // increase existing stock
        return node;
    }

    public Medicine search(String name) {
        MedicineNode cur = root;
        while (cur != null) {
            int cmp = name.compareToIgnoreCase(cur.med.getName());
            if (cmp == 0) return cur.med;
            else if (cmp < 0) cur = cur.left;
            else cur = cur.right;
        }
        return null;
    }

    public boolean sell(String name, int qty) {
        Medicine m = search(name);
        if (m == null) return false;
        if (m.getStock() < qty) return false;
        m.setStock(m.getStock() - qty);
        return true;
    }

    public void inorderPrint() { inorder(root); }
    private void inorder(MedicineNode n) {
        if (n == null) return;
        inorder(n.left);
        System.out.println(n.med);
        inorder(n.right);
    }
}
