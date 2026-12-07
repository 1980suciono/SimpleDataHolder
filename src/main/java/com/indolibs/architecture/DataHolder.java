package com.indolibs.architecture;

public interface DataHolder<T> {
    T getData();
    DataHolder<T> setData(T newData);

    DataHolder<T> useOriginTag(String originTag);
    DataHolder<T> useOriginObj(Object originObj);
    DataHolder<T> clearOrigin();

    String currentOriginTag();
    Object currentOriginObj();

    DataHolder<T> clear();
    boolean isEmpty();
    T getOrDefault(T defaultValue);

    void addOnDataChangeListener(OnDataChangeListener<T> listener);
    void removeOnDataChangeListener(OnDataChangeListener<T> listener);
    DataHolder<T> clearListeners();

    DataHolder<T> attach(OnDataChangeListener<T> listener);
    DataHolder<T> detach(OnDataChangeListener<T> listener);

    interface OnDataChangeListener<T> {
        void onDataChanged(T oldValue, T newValue);
    }
}