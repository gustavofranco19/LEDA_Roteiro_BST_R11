package adt.bst.extended;

import adt.bst.BSTImpl;
import adt.bst.BSTNode;

/**
 * Note que esta classe estende sua implementacao de BST (BSTImpl).
 * Dependendo do design que voce use, sua BSTImpl precisa ter apenas funcionando
 * corretamente o metodo insert para que voce consiga testar esta classe.
 */
public class FloorCeilBSTImpl extends BSTImpl<Integer> implements FloorCeilBST {

	private void buildTree(Integer[] array, int index){
		if(array != null && index < array.length){
			this.insert(array[index]);
			buildTree(array, index + 1);
		}
	}

	@Override
	public Integer floor(Integer[] array, double numero) {
		Integer resp = null;
		if(array != null && array.length > 0){
			this.root = new BSTNode<>();
			buildTree(array, 0);
			resp = floor(this.root, numero);
		}
		return resp;
	}

	private Integer floor(BSTNode<Integer> node, double numero){
		Integer resp = null;
		if(!node.isEmpty()){
			if(numero == node.getData()){
				resp = node.getData();
			} else if(numero < node.getData()){
				resp = floor((BSTNode<Integer>) node.getLeft(), numero);
			} else {
				resp = node.getData();
				Integer candidate = floor((BSTNode<Integer>) node.getRight(), numero);
				if(candidate != null && candidate > resp){
					resp = candidate;
				}
			}
		}
		return resp;
	}


	@Override
	public Integer ceil(Integer[] array, double numero) {
		Integer resp = null;
		if(array != null && array.length > 0){
			this.root = new BSTNode<>();
			buildTree(array, 0);
			resp = ceil(this.root, numero);
		}
		return resp;
	}
	private Integer ceil(BSTNode<Integer> node, double numero){
		Integer resp = null;
		if(!node.isEmpty()){
			if(numero == node.getData()){
				resp = node.getData();
			} else if(numero > node.getData()){
				resp = ceil((BSTNode<Integer>) node.getRight(), numero);
			} else {
				resp = node.getData();
				Integer candidate = ceil((BSTNode<Integer>) node.getLeft(), numero);
				if(candidate != null && candidate < resp){
					resp = candidate;
				}
			}
		}
		return resp;
	}
}
