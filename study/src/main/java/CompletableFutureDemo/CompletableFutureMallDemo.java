package CompletableFutureDemo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.nio.channels.ScatteringByteChannel;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

public class CompletableFutureMallDemo {

    static List<NetMall> list = Arrays.asList(
            new NetMall("jd"),
            new NetMall("dangdang"),
            new NetMall("taobao")
    );

    public static List<String> getPriceByCompletableFuture(List<NetMall> list, String productName)
    {
        return list.stream()
                .map(netMall ->
                        CompletableFuture.supplyAsync(() ->
                                String.format(productName + " in %s price is %.2f",
                                        netMall.getNetMallName(),
                                        netMall.calcPrice(productName))
                        )
                )
                .collect(Collectors.toList()) // collect List<CompletableFuture<String>>
                .stream()
                .map(CompletableFuture::join) // join each future to get the result
                .collect(Collectors.toList()); // final List<String>
    }

    public static List<String> getPrice(List<NetMall> list, String productName)
    {
        return list
                .stream()
                .map(netMall ->
                        String.format(productName + "in %s price is %.2f",
                                netMall.getNetMallName(),
                                netMall.calcPrice(productName)))
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        // System.out.println(ThreadLocalRandom.current().nextDouble() * 2 + "mysql".charAt(0));
        long startTime = System.currentTimeMillis();
        List<String> list1 = getPrice(list, "mysql");

        for (String element : list1) {
            System.out.println(element);
        }
        long endTime = System.currentTimeMillis();
        System.out.println("----costTime: " + (endTime - startTime) + "milliseconds");
        System.out.println("----------");

        long startTime2 = System.currentTimeMillis();
        List<String> list2 = getPriceByCompletableFuture(list, "mysql");
        for (String element : list2) {
            System.out.println(element);
        }
        Long endTime2 = System.currentTimeMillis();
        System.out.println("----costTime: " + (endTime2 - startTime2) + "milliseconds");




    }

}


class NetMall
{
    @Getter
    private String netMallName;

    public NetMall(String netMallName) {
        this.netMallName = netMallName;
    }

    public double calcPrice(String productName) {
        try {TimeUnit.SECONDS.sleep(1); } catch (InterruptedException e) {e.printStackTrace();}

        return ThreadLocalRandom.current().nextDouble() * 2 + productName.charAt(0);
    }
}


// future does not need to throw an exception
// System.out.println(completableFuture.join());