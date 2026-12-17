import java.util.Set;
import java.util.HashMap;
import java.util.Collection;
import java.util.Iterator;

public class MySet<E> implements Set<E>{
    private static final Object PRESENT=Boolean.TRUE;
    private final HashMap<E,Object> map=new HashMap<>();
    @Override public int size(){
            return map.size();
    }
    @Override public boolean isEmpty(){
        return map.isEmpty();
    }
    @Override public boolean contains(Object o){
        return map.containsKey(o);
    }
    @Override public boolean add(E element){
        return map.put(element,PRESENT)==null;
    }
    @Override public boolean remove(Object element){
        return map.remove(element)==PRESENT;
    }
    @Override public Iterator<E> iterator(){
        return map.keySet().iterator();
    }
    @Override public boolean containsAll(Collection<?> c){
//        for(Object o:c){
//            if(!map.containsKey(o)) return false;
//        }
//        return true;
        return map.keySet().containsAll(c);
    }
    @Override public boolean addAll(Collection<? extends E> c){
       boolean changed=false;
        for(E o:c){
            if(this.add(o)) changed=true;
        }
        return changed;
    }
    @Override public boolean removeAll(Collection<?> c){
//        boolean changed=false;
//        for(Object o:c){
//            if(this.remove(o)) changed=true;
//        }
//        return changed;
        return map.keySet().removeAll(c);
    }
    @Override public boolean retainAll(Collection<?> c){
//        boolean changed=false;
//        Iterator<E> it=map.keySet().iterator();
//        while(it.hasNext()){
//            E e=it.next();
//            if(!c.contains(e)){
//                it.remove();
//                changed=true;
//            }
//        }
//        return changed;
         return map.keySet().retainAll(c);
    }
    @Override public void clear(){
        map.clear();
    }
    @Override public Object[] toArray(){
        return null;
    }
    @Override public <T> T[] toArray(T[] a){
        return null;
    }
    @Override public String toString(){
        return map.keySet().toString();
    }

}
