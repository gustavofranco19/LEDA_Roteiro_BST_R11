package adt.bst;

import java.util.ArrayList;
import java.util.Arrays;

public class BSTImpl<T extends Comparable<T>> implements BST<T> {

	protected BSTNode<T> root;

	public BSTImpl() {
		root = new BSTNode<T>();
	}

	public BSTNode<T> getRoot() {
		return this.root;
	}

	@Override
	public boolean isEmpty() {
		return root.isEmpty();
	}

	@Override
	public int height() {
		return height(root);
	}

	private int height(BSTNode<T> node){
		int resp = -1;
		if(!node.isEmpty()){
			resp = 1 + Math.max(height((BSTNode<T>) node.getLeft()),
			height((BSTNode<T>) node.getRight()));
		}
		return resp;
	}

	@Override
	public BSTNode<T> search(T element) {
		BSTNode<T> resp = new BSTNode<>();
		if(element != null){
			resp = search(element, root);
		}
		return resp;
	}

	private BSTNode<T> search(T element, BSTNode<T> node){
		BSTNode<T> resp = new BSTNode<>();
		if(!node.isEmpty()){
			if(element.compareTo(node.getData()) == 0){
				resp = node;
			} else if(element.compareTo(node.getData()) < 0){
				resp = search(element, (BSTNode<T>) node.getLeft());
			} else {
				resp = search(element, (BSTNode<T>) node.getRight());
			}
		}
		return resp;
	}

	@Override
	public void insert(T element) {
		if(element != null){
			insert(element, root);
		}
	}

	private void insert(T element, BSTNode<T> node){
		if(node.isEmpty()){
			node.setData(element);
			node.setLeft(new BSTNode<>());
			node.setRight(new BSTNode<>());
			node.getLeft().setParent(node);
			node.getRight().setParent(node);
		} else {
			if(element.compareTo(node.getData()) < 0){
				insert(element, (BSTNode<T>) node.getLeft());
			} else if(element.compareTo(node.getData()) > 0){
				insert(element, (BSTNode<T>) node.getRight());
			}
		}
	}

	@Override
	public BSTNode<T> maximum() {
		return maximum(root);
	}

	private BSTNode<T> maximum(BSTNode<T> node){
		BSTNode<T> resp = null;
		if(!node.isEmpty()){
			if(node.getRight().isEmpty()){
				resp = node;
			} else {
				resp = maximum((BSTNode<T>) node.getRight());
			}
		}
		return resp;
	}

	@Override
	public BSTNode<T> minimum() {
		return minimum(root);
	}

	private BSTNode<T> minimum(BSTNode<T> node){
		BSTNode<T> resp = null;
		if(!node.isEmpty()){
			if(node.getLeft().isEmpty()){
				resp = node;
			} else {
				resp = minimum((BSTNode<T>) node.getLeft());
			}
		}
		return resp;
	}


	@Override
	public BSTNode<T> sucessor(T element){
		BSTNode<T> resp = null;
		BSTNode<T> node = search(element);
		if(!node.isEmpty()){
			if(!node.getRight().isEmpty()){
				resp = minimum((BSTNode<T>) node.getRight());
			} else {
				BSTNode<T> parent = (BSTNode<T>) node.getParent();
    			BSTNode<T> current = node;
    			while(parent != null && !parent.isEmpty() &&
          			current.equals(parent.getRight())){
        			current = parent;
        			parent = (BSTNode<T>) parent.getParent();
				}
				resp = parent;
			}
		}
		return resp;
	}

	@Override
	public BSTNode<T> predecessor(T element) {
		BSTNode<T> resp = null;
		BSTNode<T> node = search(element);
		if(!node.isEmpty()){
			if(!node.getLeft().isEmpty()){
				resp = maximum((BSTNode<T>) node.getLeft());
			} else {
				BSTNode<T> parent = (BSTNode<T>) node.getParent();
				BSTNode<T> current = node;
				while(parent != null && !parent.isEmpty() &&
					current.equals(parent.getLeft())){
					current = parent;
					parent = (BSTNode<T>) parent.getParent();
				}
				resp = parent;
			}
		}
		return resp;
	}

	public void remove(T element) {
		BSTNode<T> node = search(element);
		if (!node.isEmpty()) {
			remove(node);
		}
	}

	private boolean hasOneChild(BSTNode<T> node){
		boolean resp = (!node.getLeft().isEmpty() && node.getRight().isEmpty()) || 
		(node.getLeft().isEmpty() && !node.getRight().isEmpty());
		return resp;
	}

	private void remove(BSTNode<T> node) {
		if (node.isLeaf()) {
			node.setData(null);
		} else if (hasOneChild(node)) {
			BSTNode<T> child;
			if (!node.getLeft().isEmpty()) {
				child = (BSTNode<T>) node.getLeft();
			} else {
				child = (BSTNode<T>) node.getRight();
			}
			if (node != root) {
				if (node.getData().compareTo(node.getParent().getData()) < 0) {
					node.getParent().setLeft(child);
				} else {
					node.getParent().setRight(child);
				}
				child.setParent(node.getParent());
			} else {
				this.root = child;
				child.setParent(null);
			}
		} else {
			BSTNode<T> sucessor = sucessor(node.getData());
			node.setData(sucessor.getData());
			remove(sucessor);
		}
	}


	@Override
	public T[] preOrder() {
		ArrayList<T> result = new ArrayList<>();
		preOrder(root, result);
		return result.toArray((T[]) new Comparable[result.size()]);
	}
	private void preOrder(BSTNode<T> node, ArrayList<T> lista){
		if(!node.isEmpty()){
			lista.add(node.getData());
			preOrder((BSTNode<T>) node.getLeft(), lista);
			preOrder((BSTNode<T>) node.getRight(), lista);
		}
	}

	@Override
	public T[] order() {
		ArrayList<T> result = new ArrayList<>();
		order(root, result);
		return result.toArray((T[]) new Comparable[result.size()]);
	}

	private void order(BSTNode<T> node, ArrayList<T> lista){
		if(!node.isEmpty()){
			order((BSTNode<T>) node.getLeft(), lista);
			lista.add(node.getData());
			order((BSTNode<T>) node.getRight(), lista);
		}
	}

	@Override
	public T[] postOrder() {
		ArrayList<T> result = new ArrayList<>();
		postOrder(root, result);
		return result.toArray((T[]) new Comparable[result.size()]);
	}

	private void postOrder(BSTNode<T> node, ArrayList<T> lista){
		if(!node.isEmpty()){
			postOrder((BSTNode<T>) node.getLeft(), lista);
			postOrder((BSTNode<T>) node.getRight(), lista);
			lista.add(node.getData());
		}
	}

	/**
	 * This method is already implemented using recursion. You must understand
	 * how it work and use similar idea with the other methods.
	 */
	@Override
	public int size() {
		return size(root);
	}

	private int size(BSTNode<T> node) {
		int result = 0;
		// base case means doing nothing (return 0)
		if (!node.isEmpty()) { // indusctive case
			result = 1 + size((BSTNode<T>) node.getLeft())
					+ size((BSTNode<T>) node.getRight());
		}
		return result;
	}

	public T[] descendingLeaves(){ 
		ArrayList<T> result = new ArrayList<>();
		descendingLeaves(root, result);
		return result.toArray((T[]) new Comparable[result.size()]);
	}

	private void descendingLeaves(BSTNode<T> node, ArrayList<T> lista){
		if(node.getLeft().isEmpty() && node.getRight().isEmpty()){
			lista.add(node.getData());
		} else {
			descendingLeaves((BSTNode<T>) node.getRight(), lista);
			descendingLeaves((BSTNode<T>) node.getLeft(), lista);
		}
	}

	public T[] nodesAtDistance(int d){
		ArrayList<T> lista = new ArrayList<>();
		nodesAtDistance(root, d, lista);
		return lista.toArray((T[]) new Comparable[lista.size()]);
	}

	private void nodesAtDistance(BSTNode<T> node, int d, ArrayList<T> lista){
		if(!node.isEmpty()){
			if(d == 0){
				lista.add(node.getData());
			} else {
				nodesAtDistance((BSTNode<T>) node.getLeft(), d - 1, lista);
				nodesAtDistance((BSTNode<T>) node.getRight(), d - 1, lista);
			}
		}
	}

	public T[] nodesUntilDistance(int d){
		ArrayList<T> lista = new ArrayList<>();
		nodeUntilDistance(root, lista, d);
		return lista.toArray((T[]) new Comparable[lista.size()]);
	}

	private void nodeUntilDistance(BSTNode<T> node, ArrayList<T> lista, int d){
		if(!node.isEmpty() && d >= 0){
			lista.add(node.getData());
			nodeUntilDistance((BSTNode<T>) node.getLeft(), lista, d - 1);
			nodeUntilDistance((BSTNode<T>) node.getRight(), lista, d - 1);
		}
	}

	public T[] path(T elem){
		ArrayList<T> lista = new ArrayList<>();
		path(root, elem, lista);
		return lista.toArray((T[]) new Comparable[lista.size()]);
	}
	private void path(BSTNode<T> node, T elem, ArrayList<T> lista){
		if(node.isEmpty()){
			lista.clear();
		} else {
			if(elem.compareTo(node.getData()) < 0){
				lista.add(node.getData());
				path((BSTNode<T>) node.getLeft(), elem, lista);
			} else if(elem.compareTo(node.getData()) > 0){
				lista.add(node.getData());
				path((BSTNode<T>) node.getRight(), elem, lista);
			} else {
				lista.add(node.getData());
			}
		}
	}

	public void mirror(){
		mirror(root);
	}
	private void mirror(BSTNode<T> node){
		if(node.getLeft().isEmpty() && node.getRight().isEmpty()){
		} else {
			BSTNode<T> subArvesq = (BSTNode<T>) node.getLeft();
			BSTNode<T> subArvDir = (BSTNode<T>) node.getRight();
			node.setLeft(subArvDir);
			node.setRight(subArvesq);
			mirror((BSTNode<T>) node.getLeft());
			mirror((BSTNode<T>) node.getRight());
		}
	}

	public T closest(T elem){
		T resp = null;
		if(!root.isEmpty()){
			resp = closest(root, elem);
		}
		return resp;
	}
	private T closest(BSTNode<T> node, T elem){
		T resp = null;
		T candidate = null;
		if(!node.isEmpty()){
			resp = node.getData();
			if(node.getData().compareTo(elem) > 0){
				candidate = closest((BSTNode<T>) node.getLeft(), elem);
			} else if (node.getData().compareTo(elem) < 0){
				candidate = closest((BSTNode<T>) node.getRight(), elem);
			}

			if(candidate != null){
				Integer d1 = Math.abs((Integer) elem - (Integer) resp);
				Integer d2 = Math.abs((Integer) elem - (Integer) candidate);
				if(d2 < d1){
					resp = candidate;
				}
			}
		}
		return resp;
	}
}

class Main {
	public static void main(String[] args) {
		BSTImpl<Integer> bst = new BSTImpl<>();
		Integer[] array = {10, 8, 11, 7, 9};
		for(int i = 0; i < array.length; i ++){
			bst.insert(array[i]);
		}
		System.out.println(Arrays.toString(bst.preOrder()));
		bst.mirror();
		System.out.println(Arrays.toString(bst.preOrder()));
	}
}