interface govt_emp{
    abstract void retirement_fund();
    abstract void ta_da();
    abstract void OT();
    default void food(){
        System.out.println("one meal");
    }
    default void holiday(){
        System.out.println("every public holiday");
    }

    }
    interface priv_emp{
        abstract void working_hours();
        abstract void OT();
        abstract void pf();
        default void shifts(){
            System.out.println("default no shift");
        }

    }
    class srit implements priv_emp{
        public void working_hours(){
            System.out.println("7");
        }
        public void OT(){
            System.out.println("wage depends on dept");
        }
        public void pf(){
            System.out.println("3-4.7%");
        }
    }
    class jntu implements govt_emp{
        public void retirement_fund(){
            System.out.println("10%");
        }
        public void ta_da(){
         System.out.println("Is not provided here");   
        } 
    public void OT(){
        System.out.println("will depend");
    }
    public void food(){
        System.out.println("no food is provided until it is special event");
    }
   }
   class rtc implements govt_emp,priv_emp{
    public void retirement_fund(){
        System.out.println("only if he is govt emp");
    }
     public void OT(){
        System.out.println("wage is provided with work bases not time.");
    }
    public void pf(){
        System.out.println("mostly not available");
    }
    public void working_hours(){
        System.out.println("destination based");
    }
    public void ta_da(){
        System.out.println("only for govt emp");
    }
    public void shifts(){
        System.out.println("available both");
    }
   }
   abstract class A{
    public int x;
    A(){
        System.out.println("hi,im in abst");
    }
    void show(){
        System.out.println("im concrete");
    }
    abstract void cse();
   }
   class B extends A{
    public int x=100;
    void show(){
        super.show();
        System.out.println("hiii");
    }
    void abst_disp(){
        super.show();
    }
    void cse(){
        System.out.println("cse");
    }
   }
   class Interface{
    public static void main(String[] args){
        rtc r = new rtc();
        r.OT();
        r.food();
        r.shifts();
        r.holiday();
        B obj = new B();
        obj.cse(); 
        obj.show();
        obj.abst_disp();
    }
   }

