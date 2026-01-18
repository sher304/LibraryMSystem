create table Publisher (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(255)
);

create table Author (
    id INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(255)
);

create table Book (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255),
    price int,
    publisher_id int ,
    foreign key (publisher_id) references Publisher(id)
);


create table Book_Author(
    book_id INT,
    author_id INT,
    foreign key (book_id) references Book(id),
    foreign key (author_id) references Author(id)
);
