//Task: Create a generic class DataStore<T> that can store and retrieve objects of any type.

package org.studentRecordManagement;

import java.util.ArrayList;
import java.util.List;

public class DataStore<T> {
    private List<T> dataList = new ArrayList<>();

    public void add(T item){
        dataList.add(item);
    }

    public List<T> getDataList(){
        return dataList;
    }
}
