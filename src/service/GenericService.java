package service;

public interface GenericService <T>{
    String add(T t);

    void removeById(Long id);

    String updateById(Long id, T t);
}
