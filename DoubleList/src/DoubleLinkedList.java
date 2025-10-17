public class DoubleLinkedList {
Node head;
    public void add(int data){
    Node newNode= new Node(data);
    if(head==null){
    head=newNode;
    return;
    }
    Node current=head;
    while(current.next!=null){
    current=current.next;
    }
    current.next=newNode; //guarda el nuevo nodo
    newNode.prev=current; //en el nuevo nodo guarda la referencia del anterior
    }
//imprimir normal
public void imprimir(){
if(head==null){
System.out.println("La lista esta vacia");
return;
}
 Node current=head;
while(current!=null){
System.out.println(current.data);
current=current.next;
}
System.out.println("null");

}
//imprimir alrevez
public void imprimirB(){
if(head==null){
System.out.println("La lista esta vacia");
return;
}
 Node current=head;
    while(current.next!=null){
    current=current.next;
    }
    while(current!=null){
    System.out.println(current.data);
    current=current.prev;
    }
System.out.println("null");

}
 //para remover
 public void remove(int data){
   if (head == null) return;
  Node current = head;
        while (current!=null){
            if(current.data==data){
                break;
            }
          current=current.next;
        }
        if(current==null){
            System.out.println("no hay nada que buscas");
            return;
        }
      if(current==head){
        head=current.next;
        if(head!=null){
            head.prev=null;
        }else{
              current.prev.next=current.next; 
            if(current.next!=null){  
                current.next.prev=current.prev;
            }
        }
      }
    } 
}

