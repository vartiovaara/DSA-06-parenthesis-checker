package oy.tol.tra;

/**
 * An implementation of the StackInterface.
 *
 * @param <E> The type of the elements held in the stack.
 */
public class StackImplementation<E> implements StackInterface<E> {

   private Object[] itemArray;
   private int currentIndex = -1;
   private static final int DEFAULT_STACK_SIZE = 10;

   /**
    * Allocates a stack with a default capacity.
    * @throws StackAllocationException if the array cannot be allocated.
    */
   public StackImplementation() throws StackAllocationException {
      this(DEFAULT_STACK_SIZE);
   }

   /**
    * Allocates a stack with the given capacity.
    * @param capacity The capacity of the stack.
    * @throws StackAllocationException If cannot allocate room for the internal array.
    */
   public StackImplementation(int capacity) throws StackAllocationException {
      
      if (capacity < 2)
         throw new StackAllocationException("Stack capacity must be at least two, was " + capacity);

      try {
         itemArray = new Object[capacity];
      } catch (OutOfMemoryError e) {
         throw new StackAllocationException("Cannot allocate room for the stack");
      }
   }


   private void realloc() throws StackAllocationException {

      int newCapacity = itemArray.length * 2;

      try {
         Object[] newArray = new Object[newCapacity];
         System.arraycopy(itemArray, 0, newArray, 0, itemArray.length);
         
         itemArray = newArray;
      } catch (OutOfMemoryError e) {
         throw new StackAllocationException("Cannot reallocate room for the stack");
      }
   }


   @Override
   public int capacity() {
      return itemArray.length;
   }

   @Override
   public void push(E element) throws StackAllocationException, NullPointerException {

      if (element == null)
         throw new NullPointerException("Element to push must not be null");
      
      if (currentIndex + 1 >= itemArray.length)
         realloc();
      
      itemArray[++currentIndex] = element;
   }

   @SuppressWarnings("unchecked")
   @Override
   public E pop() throws StackIsEmptyException {

      if (isEmpty())
         throw new StackIsEmptyException("Cannot pop from an empty stack");
      
      E element = (E) itemArray[currentIndex];
      itemArray[currentIndex--] = null;
      return element;
   }

   @SuppressWarnings("unchecked")
   @Override
   public E peek() throws StackIsEmptyException {

      if (isEmpty())
         throw new StackIsEmptyException("Cannot peek an empty stack");
      
      return (E) itemArray[currentIndex];
   }

   @Override
   public int size() {
      return currentIndex + 1;
   }

   @Override
   public void clear() {
      currentIndex = -1;
   }

   @Override
   public boolean isEmpty() {
      return currentIndex < 0;
   }

   @Override
   public String toString() {

      StringBuilder strBuilder = new StringBuilder("[");
      
      for (var i = 0; i <= currentIndex; i++) {

         strBuilder.append(itemArray[i].toString());
         if (i < currentIndex)
            strBuilder.append(", ");
      }
      strBuilder.append("]");
      return strBuilder.toString();
   }
}
