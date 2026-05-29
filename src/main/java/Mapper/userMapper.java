package Mapper;

import Pojo.User;
import com.github.yulichang.base.MPJBaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface userMapper extends MPJBaseMapper<User> {
    @Select("xxxxx")
    List<User>getOrder(@Param("")long userid);
}
