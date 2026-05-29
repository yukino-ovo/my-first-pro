package Server;

import Mapper.userMapper;
import Pojo.Order;
import Pojo.User;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.github.yulichang.query.MPJLambdaQueryWrapper;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import jakarta.annotation.Resource;
import javassist.compiler.ast.Keyword;
import org.springframework.boot.autoconfigure.security.SecurityProperties;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.spi.SelectorProvider;
import java.util.Set;

@Service
public class userServer {
    @Resource
    private userMapper userMapper;
    public void getUserDate(int userId){
        //继承的是mpj的高级连表查询依赖，相较于普通的mp，连表查询更强。
        //存在两个不同的lam，要使用这个短的，才正确的。
        MPJLambdaWrapper<User>wrapper=new MPJLambdaWrapper<>();
        //一个完整的mpj的高级查询，包含各种特性。
        //先查出这个表的全部数据。
        wrapper.selectAll(User.class)
                //先左连接一张表，后续跟的是筛选条件
                .leftJoin(Order.class,Order::getUserId,User::getUserId)
                //这个方法的作用，前面左连接了这个表，这个直接将这个表的数据映射到dto中的完整属性。
                //也就是dto（最终结果接收对象）中有一个order对象，里面包含order表的属性，从而发挥作用。
                .selectAssociation(Order.class,"get")
                //select就是普通的get一个参数，平铺到返回的dto的同名属性上。
                .select()
                .like()
                //eq可以很流畅的书写条件，如果userid存在，要求必须与order的相同
                .eq(userId!=null,Order::getUserId,userId)
                .between()
                //第一个参数获取状态，第二个参数传一个列表进去，进行匹配。
                .in("getstatus","list")
                .gt()
                //大于,可以连接子查询
                .lt("new selector")
                .orderBy()
                .distinct();
        //普通的mp的单表查询的例子
        LambdaQueryWrapper<User>wrapper1=new LambdaQueryWrapper<User>();
        //手动选择需要查询的数据，避免查询全部
        String keyword=new String("111");
        //如果是希望为select *，那么你不需要写select这一步，或者直接select("*“)；
        wrapper.select(Order::getOrderNo)
                //模糊匹配的查询
                //参数：1.是否生效，看到Boolean就i想到-动态sql的优化，不为null才进行拼接，此处就是key不为null
                .like("boolean",Order::getOrderName, keyword)
                //利用and生成一个独立的子条件，避免与之前的影响。
                        .and(w->w.in().or().ge())
                //这里可以使用数据库函数
                //apply用于使用库函数，insql和exist就是正常的in和exisit，其中insql使用的是第一个参数为核心字段，第二个字段是自己写的查询sql，
                // 然后是last，用于拼接最后的补充sql，一般是limit或者强制索引。
                //然后是排序，排序是可以先按xxx拍，后按xx排，按照顺序写就可以了。
                .apply().inSql().exists().last().groupBy().orderBy().orderBy();

        userMapper.selectJoinList(User.class,wrapper);
        userMapper.selectList(wrapper1);



        //TODO:关于stream API和相关知识的补齐学习。

    }
}
