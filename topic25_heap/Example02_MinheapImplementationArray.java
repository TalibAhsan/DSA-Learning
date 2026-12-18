package topic25_heap;
class MinHeap{
    int [] arr;
    int size;
    MinHeap(int capacity){
        arr = new int[capacity];
        size = 0;
    }
    public void add(int num){
        arr[size++] = num;
        upheapify(size-1);
    }
    public void upheapify(int idx) {
        int parent = (idx - 1) / 2;
        if (arr[idx] < arr[parent]) {
            swap(idx, parent);
            upheapify(parent);
        }
    }
        public void swap(int i, int j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = arr[i];
        }
        public int peek() throws Exception{
        if(size==0){
            throw new Exception("heap is empty");
        }

        return arr[0];
        }
        public int size(){
        return size;
        }
        
    }

public class Example02_MinheapImplementationArray {
    public static void main(String[] args){
        MinHeap pq = new MinHeap(10);
       pq.add(0);
        pq.add(12);
        pq.add(23);
        pq.add(5);
        System.out.println(pq.size);
        pq.add(8);
        System.out.println(pq.size());

    }



}
