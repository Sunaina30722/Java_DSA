class Node {
	private String data;
	private Node next;
	
	public Node(String data){
		this.data=data;
	}
	public void setData(String data){
		this.data = data;
	}
	public void setNext(Node node){
		this.next = node;
	}
	public String getData(){
		return this.data;
	}
	public Node getNext(){
		return this.next;
	}
}

class LinkedList {
	
	private Node head;
	private Node tail;
	
	public Node getHead(){
		return this.head;
	}
	public Node getTail(){
		return this.tail;
	}
	public void addAtEnd(String data){
		//Create a new node
		Node node = new Node(data);
		
		//Check if the list is empty, 
		//if yes, make the node as the head and the tail
		if(this.head == null)
			this.head=this.tail=node;
		else{
    		//If the list is not empty, add the element at the end
    		this.tail.setNext(node);
    		//Make the new node as the tail
    		this.tail=node;
		}

	}
	
	
	public void addAtBeginning(String data){
		//Create a new node
		Node node = new Node(data);
		
		//Check if the list is empty, 
		//if yes, make the node as the head and the tail
		if(this.head == null)
			this.head=this.tail=node;
		else{
    		//If the list is not empty, add the element at the beginning
        node.setNext(this.getHead());
        this.head = node;
    }
        
	}

  public Node find(String data) {
    
  Node temp = this.getHead();
  while(temp != null) {
    if(temp.getData().equals(data)) {
      return temp;
    }
    temp = temp.getNext();
  }
  return null;
  }

  public void insert(String data, String dataBefore) {
    Node node;
    Node temp = this.find(dataBefore);
    if(temp != null) {
      node = new Node(data);
      node.setNext(temp.getNext());
      temp.setNext(null);
      temp.setNext(node);
      if(temp == this.tail) {
        this.tail = node;
      }
    } else {
      System.out.println("Node before is not found");
    }
  }

  public void delete(String data) {
    Node temp = this.find(data);
    if(temp != null) {
      if(temp == this.head) {
        this.head = temp.getNext();
        if(temp == this.tail) {
          this.tail = null;
        }
      } else {
        Node newTemp = this.getHead();
        while(newTemp != null) {
          if(newTemp.getNext() == temp) {
            newTemp.setNext(temp.getNext());
            temp.setNext(null);
            if(this.tail == temp) {
              this.tail = newTemp;
            }
            break;/*To avoid wasting extra iterations traversing 
            the rest of the list in case of deleting a middle node*/
          } else {
            newTemp = newTemp.getNext();
          }
        }
      }
    }
    else {
      System.out.println("The node to be deleted is not found");
    }
  }
	
}

class DeleteInSLL{
	public static void main(String args[]){
		LinkedList list = new LinkedList();
		list.addAtEnd("Milan");
		list.addAtEnd("Venice");
		list.addAtEnd("Munich");
		list.addAtBeginning("Nice");
    list.addAtEnd("Paris");
    list.insert("Chicago", "Nice");
    list.delete("Munich");
    Node temp = list.getHead();
    while(temp != null) {
      System.out.print(temp.getData() + " -> ");
      temp = temp.getNext();
    }
    System.out.println("null");
	}
}