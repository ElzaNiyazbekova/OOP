public class Data{
    private double max;
    private double sum;
    private int cnt;

    public Data(){
        this.cnt = 0;
        this.max = 0;
        this.sum = 0;
    }

    public void insert(int n){
        sum+=n;
        cnt++;
        max = Math.max(max, n);
    }

    public double getavg(){
        return sum/cnt;
    }

    public double  getmax(){
        return max;
    }
}