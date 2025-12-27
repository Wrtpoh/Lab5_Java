public class MeowCounter implements Meowable{

    private Cat cat;
    private int count;

    public MeowCounter(Cat cat) {
        this.cat = cat;
        this.count = 0;
    }

    @Override
    public void meow() {
        cat.meow();
        count++;
    }

    public int getCount() {
        return count;
    }

}

