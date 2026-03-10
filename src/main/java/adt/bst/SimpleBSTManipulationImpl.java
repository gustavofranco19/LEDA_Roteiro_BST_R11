package adt.bst;

/**
 * - Esta eh a unica classe que pode ser modificada 
 * @author adalbertocajueiro
 *
 * @param <T>
 */
public class SimpleBSTManipulationImpl<T extends Comparable<T>> implements SimpleBSTManipulation<T> {

	@Override
	public boolean equals(BST<T> tree1, BST<T> tree2) {
		return equals((BSTNode<T>) tree1.getRoot(), (BSTNode<T>) tree2.getRoot());
	}

	private boolean equals(BSTNode<T> node1, BSTNode<T> node2){
		boolean resp;
		if(node1.isEmpty() && node2.isEmpty()){
			resp = true;
		} else if(node1.isEmpty() || node2.isEmpty()){
			resp = false;
		} else if(!node1.getData().equals(node2.getData())){
			resp = false;
		} else {
			resp = equals((BSTNode<T>) node1.getLeft(), (BSTNode<T>) node2.getLeft()) &&
			 	   equals((BSTNode<T>) node1.getRight(), (BSTNode<T>) node2.getRight());
		}
		return resp;
	}

	@Override
	public boolean isSimilar(BST<T> tree1, BST<T> tree2) {
		return isSimilar((BSTNode<T>) tree1.getRoot(), (BSTNode<T>) tree2.getRoot());
	}

	private boolean isSimilar(BSTNode<T> node1, BSTNode<T> node2){
		boolean resp;
		if(node1.isEmpty() && node2.isEmpty()){
			resp = true;
		} else if(node1.isEmpty() || node2.isEmpty()){
			resp = false;
		} else {
			resp = isSimilar((BSTNode<T>) node1.getLeft(), (BSTNode<T>) node2.getLeft()) &&
			 	   isSimilar((BSTNode<T>) node1.getRight(), (BSTNode<T>) node2.getRight());
		}
		return resp;
	}

	@Override
	public T orderStatistic(BST<T> tree, int k) {
		return orderStatistic((BSTNode<T>) tree.getRoot(), k);
	}

	private T orderStatistic(BSTNode<T> node, int k) {
		T resp = null;
		if(!node.isEmpty()){
			int estatisticaNode = 1 + size((BSTNode<T>) node.getLeft());
			if(k == estatisticaNode){
				resp = node.getData();
			} else if(k < estatisticaNode){
				resp = orderStatistic((BSTNode<T>) node.getLeft(), k);
			} else {
				resp = orderStatistic((BSTNode<T>) node.getRight(), k - estatisticaNode);
			}
		}
		return resp;
	}

	private int size(BSTNode<T> node){
		int resp = 0;
		if(!node.isEmpty()){
			resp = 1 + size((BSTNode<T>) node.getLeft()) + size((BSTNode<T>) node.getRight());
		}
		return resp;
	}
}
