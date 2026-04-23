package CS215Project;

public class BSTRecords {
	
	private class TNode{
		public AIJobRecord item;
		public TNode left;
		public TNode right; 
	
	
	public TNode(AIJobRecord newitem) {
		item = newitem;
		left = null;
		right = null;
	}
  }
	
	private TNode root;
	
	public BSTRecords() {
		root = null;
	}
	
	public boolean isEmpty() {
		return root == null;
	}
	
	private TNode insert(TNode curnode, AIJobRecord newitem) {
		if(curnode == null) {
			curnode = new TNode(newitem);
		}
		else if (newitem.getAutoRisk() < curnode.item.getAutoRisk()) {
			curnode.left = insert(curnode.left, newitem);
		}
		else{
			curnode.right = insert(curnode.right, newitem);
		}
		return curnode;
	}
	
	public void putItem(AIJobRecord newitem) {
		root = insert(root, newitem);
	}
	
	private void printAutoRisk(TNode curnode, double riskLevel) {
		if(curnode != null) {
			if(riskLevel < curnode.item.getAutoRisk()) {
				printAutoRisk(curnode.left, riskLevel);
			}
			else if(riskLevel > curnode.item.getAutoRisk()) {
				printAutoRisk(curnode.right, riskLevel);
			}
			else {
				printAutoRisk(curnode.left, riskLevel);
				curnode.item.printRecord();
				printAutoRisk(curnode.right, riskLevel);
			}
		}
		
	}
	
	public void printRecords(int riskLevel) {
		if(isEmpty()) {
			System.out.println("Tree is empty.");
		}
		else {
			printAutoRisk(root, riskLevel);
		}
	}

}
