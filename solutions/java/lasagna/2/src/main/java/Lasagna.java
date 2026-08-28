public class Lasagna {
    // TODO: define the 'expectedMinutesInOven()' method
public int expectedMinutesInOven(){
    int n = 40;
    return n;
}
    // TODO: define the 'remainingMinutesInOven()' method
public int remainingMinutesInOven(int n){
    int r = expectedMinutesInOven() - n;
    return r;
}
    // TODO: define the 'preparationTimeInMinutes()' method
public int preparationTimeInMinutes(int n){
    int t = 2*n;
    return t;
}
    // TODO: define the 'totalTimeInMinutes()' method
    public int totalTimeInMinutes(int m,int n){
        
        int t = preparationTimeInMinutes(m)+n;
        return t;
    }
}
