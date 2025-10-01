package daoService;

import java.util.List;

public interface GenericDaoService <T>{
    String add(T t);

    void removeById(Long id);

    String updateById(Long id, T t);

}
