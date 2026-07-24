package roadmap.stack;


class MinStack {
    class Node {
        int data;
        Node next;
        Node pre;
        Integer min;

        Node(int data) {
            this.data = data;
            this.next = null;
            this.pre = null;
            this.min = null;
        }
    }

    //    private int size = 0;
    private Node top;

    public MinStack() {
        this.top = null;
//        this.size = 0;
    }

    public void push(int value) {
        if (top == null) {
            top = new Node(value);
            top.min = value;
        } else {
            Node newNode = new Node(value);
            newNode.pre = top;
            top.next = newNode;
            top = newNode;


            top.min = Math.min(value, top.pre.min);
        }

    }

    public void pop() {
        if (top == null) {
            throw new RuntimeException("Empty");
        } else {
            top = top.pre;
            if (top != null) {
                top.next = null;
            }
        }

    }

    public int top() {
        if (top == null) {
            throw new RuntimeException("Empty");
        } else {
            return top.data;
        }
    }

    public int getMin() {
        if (top == null) {
            throw new RuntimeException("Empty");
        } else {

            return top.min;
        }
    }

}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */