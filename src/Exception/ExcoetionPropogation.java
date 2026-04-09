package Exception;

public class ExcoetionPropogation {

        void m3() {

            int x = 10 / 0; // error
        }

        void m2() {
            m3(); // propagated here
        }

        void m1() {
            m2(); // propagated further
        }
}
