package org.dsa.hashmap_implementation;

public class HashMapImplementation{
	final int size = 16;
	Entry[] buckets = new Entry[size];

	private int getBucketIndex(int key) {
		return Math.abs(Integer.hashCode(key)) % size;
	}

	public void put(Integer key, Integer value) {
		Entry node = new Entry(key, value);
		int index = getBucketIndex(key);
		System.out.println("The entry is added at index: " + index);
		Entry current = buckets[index];

		while (current != null) {
			if (current.key.equals(key)) { // checking if the new entry key is already present in the linked list
				current.value = value; // updating value
				return;
			}
			current = current.next;
		}

		node.next = buckets[index]; // marking the new node as head
		buckets[index] = node; // storing head in the array
	}

	public void getValue(Integer key) {
		int index = getBucketIndex(key);
		Entry current = buckets[index];
		while (current != null) {
			if (current.key.equals(key)) {
				System.out.println("Key: " + key + " Value:" + current.value);
				return;
			}
			current = current.next;
		}
		System.out.println("Value not found for the provided key");
	}

	public void remove(Integer key) {
		int index = getBucketIndex(key);
		Entry current = buckets[index];
		Entry previous = null;

		while (current != null) {
			if (current.key.equals(key)) {
				if (previous == null) {
					previous = current;
					buckets[index] = current.next;
					previous.next = null;
				} else {
					previous.next = current.next;
					current.next = null;
				}
				return;
			}
			previous = current;
			current = current.next;
		}
		System.out.println("key does not exist");
	}
	
	public boolean remove(Integer key , Integer value) {

		int ind = getBucketIndex(key);
		Entry current = buckets[ind];
		Entry previous=null;
		while(current!=null) {
			if(current.key.equals(key) && current.value.equals(value)) {
				if (previous == null) {
					previous = current;
					buckets[ind] = current.next;
					previous.next = null;
				} else {
					previous.next = current.next;
					current.next = null;
				}
				return true;
			}
			current = current.next;
		}	
	return false;
	}
	
	@Override
	public String toString() {
		StringBuilder res=new StringBuilder();
		int ind=0;
		res.append("{");
		int c=0;
		while(ind<size) {
			Entry curr = buckets[ind];
			while(curr!=null) {			
				if(c==0) {
					res.append(curr.key+"="+curr.value);
					c=1;
				}
				else {
					res.append(", "+curr.key+"="+curr.value);
				}
				curr=curr.next;
			}
			ind++;
		}
		res.append("}");
		
		return res.toString();
	}
	public boolean containsKey(int key) {
		int ind = getBucketIndex(key);
		Entry curr=buckets[ind];
		while(curr!=null) {
			if(curr.key.equals(key)) {
				return true;
			}
			curr=curr.next;
		}		
		return false;
		//T.C :- log(K) in worst case (or) o(n)
		//    :- o(1) in best case 
	}
	public Integer getOrDefault(Integer key , Integer defalutValue) {
		
		int ind = getBucketIndex(key);
		Entry curr = buckets[ind];
		while(curr!=null) {
			if(curr.key.equals(key)) {
				return curr.value;
			}
			curr=curr.next;
		}
		return defalutValue;
		//T.C :- log(K) or o(n)
		
	}
	public static void main(String[] args) {
		HashMapImplementation map = new HashMapImplementation();
		map.put(10, 1);
		map.put(20, 9);
		map.put(30, 5);
		map.put(30, null);
		map.getValue(30);
		System.out.println(map);
		System.out.println(map.containsKey(10));
		map.remove(10, 1);
		System.out.println(map);
	}
}
