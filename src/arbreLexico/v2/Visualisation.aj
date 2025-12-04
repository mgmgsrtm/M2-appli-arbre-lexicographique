import javax.swing.JTree;
import javax.swing.tree.*;
import javax.swing.event.*;
import java.util.Enumeration;

public privileged aspect Visualisation {
    
    // ArbreLexicographique に TreeModel を実装
    declare parents: ArbreLexicographique implements TreeModel;
    // NoeudAbstrait に TreeNode を実装
    declare parents: NoeudAbstrait implements TreeNode;

    // ArbreLexicographique に DefaultTreeModel を持たせる
    private DefaultTreeModel ArbreLexicographique.treeModel;
    // NoeudAbstrait に DefaultMutableTreeNode を持たせる
    private DefaultMutableTreeNode NoeudAbstrait.treeNode;

    // ArbreLexicographique に JTree の属性を追加
    private JTree ArbreLexicographique.vue;

    // JTree を設定するメソッドを追加
    public void ArbreLexicographique.setVue(JTree jt) {
        this.vue = jt;
    }
    
    
    
 // ajout() 後に TreeModel を更新する advice
    after(ArbreLexicographique a, String mot): 
        execution(* ArbreLexicographique.ajout(..)) && this(a) && args(mot) {
        
        if (a.vue != null) {
            // treeNode を元に DefaultTreeModel を再構築
            a.treeModel = new DefaultTreeModel(a.entree.treeNode);
            a.vue.setModel(a.treeModel);
            a.vue.repaint();
        }
    }

    // suppr() 後に TreeModel を更新する advice
    after(ArbreLexicographique a, String mot): 
        execution(* ArbreLexicographique.suppr(..)) && this(a) && args(mot) {
        
        if (a.vue != null) {
            // treeNode を元に DefaultTreeModel を再構築
            a.treeModel = new DefaultTreeModel(a.entree.treeNode);
            a.vue.setModel(a.treeModel);
            a.vue.repaint();
        }
    }
        
        
     // TreeModel の必須メソッド（まずは仮の実装でOK）
        public Object ArbreLexicographique.getRoot() {
            return treeModel.getRoot();
        }

        public Object ArbreLexicographique.getChild(Object parent, int index) {
            return ((TreeNode) parent).getChildAt(index);
        }

        public int ArbreLexicographique.getChildCount(Object parent) {
            return ((TreeNode) parent).getChildCount();
        }

        public boolean ArbreLexicographique.isLeaf(Object node) {
            return ((TreeNode) node).isLeaf();
        }

        public void ArbreLexicographique.valueForPathChanged(javax.swing.tree.TreePath path, Object newValue) {
            // 仮実装：今回は空でOK
        }

        public int ArbreLexicographique.getIndexOfChild(Object parent, Object child) {
            return ((TreeNode) parent).getIndex((TreeNode) child);
        }

        public void ArbreLexicographique.addTreeModelListener(javax.swing.event.TreeModelListener l) {
            treeModel.addTreeModelListener(l);
        }

        public void ArbreLexicographique.removeTreeModelListener(javax.swing.event.TreeModelListener l) {
            treeModel.removeTreeModelListener(l);
        }
        
        
        
     // TreeNode の必須メソッド（仮実装）
        public TreeNode NoeudAbstrait.getChildAt(int childIndex) {
            return (TreeNode) treeNode.getChildAt(childIndex);
        }

        public int NoeudAbstrait.getChildCount() {
            return treeNode.getChildCount();
        }

        public TreeNode NoeudAbstrait.getParent() {
            return treeNode.getParent();
        }

        public int NoeudAbstrait.getIndex(TreeNode node) {
            return treeNode.getIndex(node);
        }

        public boolean NoeudAbstrait.getAllowsChildren() {
            return treeNode.getAllowsChildren();
        }

        public boolean NoeudAbstrait.isLeaf() {
            return treeNode.isLeaf();
        }

        public Enumeration NoeudAbstrait.children() {
            return treeNode.children();
    }
    
    
    
    
}