package org.logyume.core;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;

public class RingBuffer<T> {
	private static final VarHandle HEAD_HANDLE;
	private static final VarHandle TAIL_HANDLE;
	
	/* Handled via VarHandle, do not manipulate */
	@SuppressWarnings("unused")private int head;
	@SuppressWarnings("unused")private int tail;
	/* ---------------------------------------- */
	
	private Object[] buffer;
	private int mask;
	
	static {
		try {
			HEAD_HANDLE = MethodHandles
					.lookup()
					.findVarHandle(RingBuffer.class, "head", int.class);
			TAIL_HANDLE = MethodHandles
					.lookup()
					.findVarHandle(RingBuffer.class, "tail", int.class);
		} catch (NoSuchFieldException | IllegalAccessException e) {
			throw new RuntimeException("uhhh", e); // Should never happen
		}
	}
	
	public RingBuffer(int capacity) {
		if(capacity <= 0 || Integer.bitCount(capacity) != 1) {
			throw new IllegalArgumentException("Capacity must be a power-of-two.");
		}
		this.buffer = new Object[capacity];
		this.mask = capacity - 1;
	}
	
	public void offer(T obj) {
		if(obj == null) return;
		int currentHead = (int) HEAD_HANDLE.getAcquire(this);
		int currentTail = (int) TAIL_HANDLE.getOpaque(this);
		
		int nextTail = (currentTail + 1) & this.mask;
		
		if(currentHead == nextTail) {
			HEAD_HANDLE.setRelease(this, (currentHead + 1) & this.mask);
		}
		this.buffer[currentTail] = obj;
		
		TAIL_HANDLE.setRelease(this, nextTail);
	}
	
	@SuppressWarnings("unchecked")
	public T poll() {
		int currentHead = (int) HEAD_HANDLE.getOpaque(this);
		int currentTail = (int) TAIL_HANDLE.getAcquire(this);
		
		if(currentHead == currentTail) {
			return null;
		}
		T obj = (T) this.buffer[currentHead];
		this.buffer[currentHead] = null;
		
		HEAD_HANDLE.setRelease(this, (currentHead + 1) & this.mask);
		
		return obj;
	}
	
	public boolean isEmpty() {
		return (int) HEAD_HANDLE.getAcquire(this) == (int) TAIL_HANDLE.getAcquire(this);
	}
	
}
