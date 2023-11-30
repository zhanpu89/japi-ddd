package top.v5it.japi.ddd.tool.test;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * @author zhanpu
 * @date 2023/4/18
 */
public class SetTest {

    Set<Status> set = Collections.synchronizedSet(new HashSet<>());

    @Before
    public void init() {
        set.add(new Status(1, false));
        set.add(new Status(0, true));
    }

    @Test
    public void test() {
//        final Iterator<Status> iterator = set.iterator();
//        while (iterator.hasNext()) {
//            final Status next = iterator.next();
//            if (next.getStatus() == 1) {
//                next.setStatus(2);
//            } else {
//                iterator.remove();
//            }
//        }
//
//        System.out.println(iterator);

//        set.forEach(t->{
//            synchronized (t) {
//                if (t.getStatus() == 0) {
//                    set.remove(t);
//                }
//            }
//        });

        set.removeIf(t -> t.getStatus() == 0);
    }

    @After
    public void print() {
        System.out.println(set);
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    static class Status {
        int status;
        boolean flag;
    }
}
