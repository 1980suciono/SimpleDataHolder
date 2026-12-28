package com.indolibs.architecture;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class SimpleDataHolder<T> implements DataHolder<T> {
    private T data;
    private String originTag;
    private Object originObj;
    private final List<OnDataChangeListener<T>> listeners = new ArrayList<>();
	private static DataHolder<?> defaultInstance;
	
    public SimpleDataHolder() {
    }

    public SimpleDataHolder(T initialData) {
        this.data = initialData;
    }
	
	public static synchronized <T> DataHolder<T> getInstance() {
        if (defaultInstance == null) {
            defaultInstance = new SimpleDataHolder<>();
        }
        return (DataHolder<T>) defaultInstance;
    }

    @Override
    public T getData() {
        return data;
    }

    @Override
    public DataHolder<T> setData(T newData) {
        T oldData = this.data;
        if (!Objects.equals(oldData, newData)) {
            this.data = newData;
            notifyListeners(oldData, newData);
        }
        return this;
    }

    @Override
    public DataHolder<T> useOriginTag(String originTag) {
        this.originTag = originTag;
        return this;
    }

    @Override
    public DataHolder<T> useOriginObj(Object originObj) {
        this.originObj = originObj;
        return this;
    }

    @Override
    public DataHolder<T> clearOrigin() {
        this.originTag = null;
        this.originObj = null;
        return this;
    }

    @Override
    public String currentOriginTag() {
        return originTag;
    }

    @Override
    public Object currentOriginObj() {
        return this.originObj;
    }

    private void notifyListeners(T oldValue, T newValue) {
        if (!listeners.isEmpty()) {
            List<OnDataChangeListener<T>> snapshot = new ArrayList<>(listeners);
            for (OnDataChangeListener<T> item : snapshot) {
                if (item != null) {
                    item.onDataChanged(oldValue, newValue);
                }
            }
        }
    }

    @Override
    public DataHolder<T> clear() {
        setData(null);
		return this;
    }

    @Override
    public boolean isEmpty() {
        return data == null;
    }

    @Override
    public T getOrDefault(T defaultValue) {
        return data != null ? data : defaultValue;
    }

    @Override
    public void addOnDataChangeListener(OnDataChangeListener<T> listener) {
        if (listener != null && !listeners.contains(listener)) {
            listeners.add(listener);
        }
    }

    @Override
    public void removeOnDataChangeListener(OnDataChangeListener<T> listener) {
        if (listener != null) {
            listeners.remove(listener);
        }
    }

    @Override
    public DataHolder<T> clearListeners() {
        listeners.clear();
		return this;
    }

    @Override
    public DataHolder<T> attach(OnDataChangeListener<T> listener) {
        addOnDataChangeListener(listener);
		return this;
    }

    @Override
    public DataHolder<T> detach(OnDataChangeListener<T> listener) {
        removeOnDataChangeListener(listener);
		return this;
    }
}