package logical_data_Structures.practicequestions;

import java.sql.PreparedStatement;

/* level : hard
A chat app stores incoming
messages in a dynamic array buffer.

Events:
You will receive these commands:

MESSAGE x → add a new message x to the buffer

DELETE → delete the most recent message

UNDO → restore the most recently deleted message

PRINT → print all current messages in order

Rules

Implement the buffer using a dynamic array (no ArrayList).

Use doubling when full and halving when 1/4 full.

Deleted messages should be stored separately
(like a Trash dynamic stack).

If UNDO is called but there are no deleted messages,
 do nothing.*/
public class DAproblem3 {
    int size;//msg in buffer
    String buffer[];
    String deleted[];
    int deletedSize;//msgs in trash

    DAproblem3(int capacity){
        buffer = new String[capacity];
        deleted = new String[capacity];
        size = 0 ;
        deletedSize = 0 ;
    }
    void message(String msg){
        if(size==buffer.length){
            resize(buffer.length*2);
        }
        buffer[size]=msg;
        size++;
    }

    void deletemessage() {
        //deletes the most recent msg so dont need to pass the parameter
        if(size == 0 ){
            return;
        }
        size--;
        if(deletedSize == deleted.length){
            resizeDeleted(deleted.length*2);
        }
        deleted[deletedSize] = buffer[size];
        deletedSize++;
        buffer[size] = null;

        if(size>0 && size == buffer.length/4){
            //shrinl
            resize(buffer.length/2);
        }
    }
    void resize(int newCap){
         String newBuff [] = new String[newCap];
        for (int i = 0 ; i < size;i++){
            newBuff[i] = buffer[i];
        }
        buffer = newBuff;
    }

    void resizeDeleted(int newCap){
        String newDel [] = new String[newCap];
        for (int i = 0 ; i < size;i++){
            newDel[i] = deleted[i];
        }
        deleted = newDel;
    }


    void undo() {
        if(deletedSize == 0 ){return;}
        deletedSize--;

        String recentDeletedMsg = deleted[deletedSize];
        deleted[deletedSize] = null;

        if(size == buffer.length){
            resize(buffer.length*2);}

        buffer[size]=recentDeletedMsg;
        size++;
    }
    void print(){
        for (int i = 0 ; i  < size ; i ++){
            System.out.print(buffer[i] + " ");
        }
    }

    public static void main(String args[]){
        DAproblem3 chat = new DAproblem3(3);

        chat.message("hi");
        chat.message("how are you");
        chat.message("its being a long day");
        chat.print();
        System.out.println("\nundoing");
        chat.undo();
        chat.print();
        System.out.println("\ndeletion");
        chat.deletemessage();
        chat.print();


    }
}
