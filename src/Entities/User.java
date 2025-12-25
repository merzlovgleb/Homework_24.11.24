package Entities;

public class User {
    private int id;
    private String name;
    private String position;
    private String username;
    private String password;
    private int age;
    private String fullName;

    public User(int id, String name, String position, String username, String password, int age, String fullName) {
        this.id = id;
        this.name = name;
        this.position = position;
        this.username = username;
        this.password = password;
        this.age = age;
        this.fullName = fullName;
        public int getId() {
            return id;
        }

        public void setId(int id) {
            if  (id < 0) throw new IllegalArgumentException("Айди должно быть положительным");
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getPosition() {
            return position;
        }

        public void setPosition(String position) {
            this.position = position;
        }

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            if (age < 18) throw new IllegalAccessException("Малыш, иди подрасти, ты еще маленький")
            this.age = age;
        }
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false; // if (o == null || ! (o instanceof User)))
            User user = (User) o;
            return id == user.id &&
                    age == user.age &&
                    fullName.equals(user.fullName) &&
                    username.equals(user.username) &&
                    password.equals(user.password) &&
                    position.equals(user.position);
        }
        @Override
        public String toString() {
            return "User{" +
                    "id=" + id +
                    ", fullName='" + fullName + '\'' +
                    ", username='" + username + '\'' +
                    ", password='" + password + '\'' +
                    ", position='" + position + '\'' +
                    ", age=" + age +
                    '}';
        }
    }

    }

