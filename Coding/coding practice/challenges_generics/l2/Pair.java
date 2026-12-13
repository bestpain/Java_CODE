package challenges_generics.l2;

public class Pair<K, V> {
    K key;
    V value;

    public Pair(K k, V v){
        key = k;
        value = v;
    }

    public K getKey(){
        return this.key;
    }

    public V getValue(){
        return this.value;
    }

    public void setKey(K key){
        this.key = key;
    }

    public void setValue(V value){
        this.value = value;
    }

    public Pair<V,K> swap(){
        return new Pair<>(value , key);
    }
}
