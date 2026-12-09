class MinStack {

    private Stack<Long> stack;

    private long min;

    public MinStack(){
        stack = new Stack<>();
    }

    public void push(int value){
        if(stack.isEmpty()) {
            stack.push((long) value);
            min = value;
        }

        else if( value >= min) {
            stack.push((long) value);
        }

        else {
            stack.push (2L * value -min); 
                min = value;
            }
        }

        public void pop() {

            long removed = stack.pop();
            if( min > removed) {
                min = 2L * min - removed;
            }
        }


        public int top(){

            long top = stack.peek();
            
            return (int) (top < min ? min : top);   
        }


        public int getMin(){

            return (int) min;
        }
    }
