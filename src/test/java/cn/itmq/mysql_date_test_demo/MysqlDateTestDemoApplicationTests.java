package cn.itmq.mysql_date_test_demo;

import org.apache.ibatis.ognl.ASTShiftRight;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.awt.geom.QuadCurve2D;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.Deque;

class MysqlDateTestDemoApplicationTests {

    @Test
    void contextLoads() {
    }
    @Test
    void peint1(){
       Deque<Integer> dq=new ArrayDeque<>();
        dq.push(2);
        dq.push(1);
        dq.push(1);
        dq.push(3);
        System.out.println(dq.pop());
    }
    private void quickSort(int[]arr,int left,int right){
        if(left<right){
            //pivot的确是需要被爬排除的
            int pivot=part(arr,left,right);
            quickSort(arr,left,pivot-1);
            quickSort(arr,pivot+1,right);
        }
    }
    private int part(int[]arr,int left,int right){
        int pivot=arr[left];
        while(left<right){
            if(left<right && arr[right]>pivot){
                right--;
            }
            arr[left]=arr[right];
            if(left<right && arr[left]<pivot){
                left++;
            }
            arr[right]=arr[left];
        }
        arr[left]=pivot;
        return left;
    }
}
