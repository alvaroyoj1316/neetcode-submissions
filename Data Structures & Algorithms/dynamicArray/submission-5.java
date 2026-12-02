class DynamicArray {
    int[] arr;
    int lastIndexInsert;

    public DynamicArray(int capacity) {
        arr = new int[capacity];
        lastIndexInsert = -1;
    }

    public int get(int i) {
        return this.arr[i];
    }

    public void set(int i, int n) {
        this.arr[i] = n;
    }

    public void pushback(int n) {
        if (this.getSize() == this.getCapacity()) {
            resize();
            this.arr[lastIndexInsert + 1] = n;
            this.lastIndexInsert++;
        } else {
            this.arr[lastIndexInsert + 1] = n;
            this.lastIndexInsert++;
        }
    }

    public int popback() {
        int retVal = arr[lastIndexInsert];
        this.lastIndexInsert--;
        return retVal;
    }

    private void resize() {
        int[] newArray = new int[this.arr.length * 2];
        for (int i = 0; i < getSize(); i++) {
            newArray[i] = this.arr[i];
        }
        this.arr = newArray;

    }

    public int getSize() {
        return lastIndexInsert + 1;
    }

    public int getCapacity() {
        return this.arr.length;
    }
}
