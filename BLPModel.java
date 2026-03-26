import java.util.ArrayList;

public class BLPModel {

    public enum Level { U, C, S, TS} // for different level: Unclassified (U),Classified (C), Secret (S) and Top Secret (TS)
    public static class Subj { // for subjects: Alice, Bob, Eve
        public String name; public Level currLevel; public Level maxLevel;
        public Subj(String name,Level curLevel,Level maxLevel){ this.name = name; this.currLevel= curLevel; this.maxLevel = maxLevel;}
    }
    public static class Obj{ // for objects: pub.txt, emails.txt, username.txt, password.txt
        public String name; public Level level;
        public Obj(String name,Level level){this.name=name; this.level=level;}
    } 
    public BLPModel(){
        newSubj("Alice", Level.U, Level.S);
        newSubj("Bob", Level.C, Level.C);
        newSubj("Eve", Level.U, Level.U);

        newObj("pub.txt", Level.U);
        newObj("emails.txt", Level.C);
        newObj("username.txt", Level.S);
        newObj("password.txt", Level.TS);
    }
    ArrayList<Subj> subjects = new ArrayList<Subj>(); //list of all subjects
    ArrayList<Obj> objects = new ArrayList<Obj>(); //list of all objects

    //Finds object by name
    public Obj getObj(String name){
        for (int i = 0; i < objects.size(); i++) {
            if (objects.get(i).name.equalsIgnoreCase(name)) return objects.get(i);
        }
        notFound("Object", name);
        return null;
    }
    //Finds subject by name
    public Subj getSubj(String name){
        for (int i = 0; i < subjects.size(); i++) {
            if (subjects.get(i).name.equalsIgnoreCase(name)) return subjects.get(i);
        }
        notFound("Subject", name);
        return null;
    }
    //Returns true if if subject and object has same level
    public boolean getLevel(String sub, String obj){
        Subj subject = getSubj(sub);
        Obj object = getObj(obj);
        if(subject == null || object == null) return false;
        if(subject.currLevel == object.level) return true;
        else return false;
    }
    //Modify the subject level
    public boolean setLevel(String sub, Level l){
        Subj subject = getSubj(sub);
        if(subject == null) return false;
        if(position(l) < position(subject.currLevel)){
            System.out.println("> DENY: " + subject.name + " not allowed to lower than current level " + subject.currLevel + "!!!"); return false;}
        if(position(l) > position(subject.maxLevel)){ 
            System.out.println("> DENY: " + subject.name + " not allowed to raise above max level " + subject.maxLevel + "!!!"); return false;}
        subject.currLevel = l;
        System.out.println(">ALLOW: " + subject.name + " level chnaged to " + l + "(Modified)");
        return true;
    }
    //Add a new subject
    public void newSubj(String name,Level curLevel,Level maxLevel){
        if(position(curLevel) > position(maxLevel)) {
            System.out.println(">[Error]" + name + "can not have level set up more than max level !!!"); return;
        }
        subjects.add(new Subj(name, curLevel, maxLevel));
    }
    // Add the new object
    public void newObj(String name,Level level){
        objects.add(new Obj(name, level));
    }
    /*
     public void newObj(String name,Level level){
        Object obj = new Obj(name, level);
        objects.add(obj);
    } */
    public boolean read(String subj, String obj){
        Subj subject = getSubj(subj);
        Obj object = getObj(obj);
        if(subject == null || object == null) return false;
        System.out.println(">ACTION: " + subject.name + " READ " + object.name + "....." );
        if(position(object.level) <= position(subject.currLevel)){
            System.out.println(">ALLOW: Object Level  (" + object.level + ") <= Subject Current Level (" + subject.currLevel + ")" ); return true;
        }
        if(position(object.level) <= position(subject.maxLevel)){
            System.out.println(">ALLOW: Object Level  (" + object.level + ") <= Subject Maximum Level (" + subject.maxLevel + ")" );
            System.out.println(">INFO: Raising " + subject.name + " current level to " + object.level);
            subject.currLevel = object.level; return true;
        }
        System.out.println("> DENY: Object Level (" + object.level + ") > Subject Maximum Level (" + subject.maxLevel + ") !!!" );
        System.out.println(">INFO: No Read Up Condition Violated !!!");
        return false;
    }
    /*
    public boolean read(String subj, String obj){
        Subj subject = getSubj(subj);
        Obj object = getObj(obj);
        if(subject == null || object == null) return false;
        System.out.println(">ACTION" + subject.name + " READ " + object.name + "....." );
        if(position(object.level) == position(subject.currLevel)){
            System.out.println(">ALLOW: Object Level  (" + object.level + ") <= Subject Current Level (" + subject.currLevel + ")" ); return true;
        }
        if(position(object.level) =< position(subject.maxLevel)){ //Error 
            System.out.println(">ALLOW Object Level  (" + object.level + ") <= Subject Maximum Level (" + subject.maxLevel + ")" );
            System.out.println(">INFO: Raising " + subject.name + " current level to " + object.level);
            subject.currLevel = object.level; return true;
        }
        System.out.println("> DENY: Object Level (" + object.level + ") > Subject Maximum Level (" + subject.maxLevel + ") !!!" );
        System.out.println(">INFO: No Read Up Condition Violated !!!");
        return false;
    } */
    public boolean write(String subj, String obj){
        Subj subject = getSubj(subj);
        Obj object = getObj(obj);
        if(subject == null || object == null) return false;
        System.out.println(">ACTION: " + subject.name + " WRITE " + object.name + "....." );
        if(position(object.level) >= position(subject.currLevel)){
            System.out.println(">ALLOW: Object Level (" + object.level + ") >= Subject Current Level (" + subject.currLevel + ")");
            return true;
        }
        System.out.println("> DENY: Object Level (" + object.level + ") < Subject Current Level (" + subject.currLevel + ") !!!" );
        System.out.println(">INFO: No Write Down Condition Violated !!!");
        return false;
    }
    /*
    public boolean write(String subj, String obj){
        Subj subject = getSubj(subj);
        Obj object = getObj(obj);
        if(subject == null || object == null) return false;
        System.out.println(">ACTION: " + subject.name + " WRITE " + object.name + "....." );
        if(position(object.level) >= position(subject.currLevel)){
            System.out.println(">ALLOW: Object Level (" + object.level + ") >= Subject Current Level (" + subject.currLevel + ")");
        }
        System.out.println("> DENY: Object Level (" + object.level + ") < Subject Current Level (" + subject.currLevel + ") !!!" );
        System.out.println(">INFO: No Write Down Condition Violated !!!");
        return false;
    } */
    public void display(){
        System.out.println("------- Current BLP State --------");
        for (Subj subj : subjects) {
            System.out.println("[Subject] " + subj.name + ": Curr=" + subj.currLevel + ", Max=" +subj.maxLevel);
        }
        for (Obj obj : objects) {
            System.out.println("[Object] " + obj.name + ": Lvl=" + obj.level );
        }
        System.out.println("---------------------------------");
    }
    public void notFound(String field, String name){
        System.out.println(">[Error]" + field + " not found: " + name );
    }
    // Finds the position of the enum
    public int position(Level level){
        return level.ordinal();
    }
}
