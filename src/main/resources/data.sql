insert into post (id, title, content, description,created_at,updated_at) values
(1, 'First Post', 'This is the content of the first post.', 'A brief description of the first post.', now(), now()),
(2, 'Second Post', 'This is the content of the second post.', 'A brief description of the second post.', now(), now()),
(3, 'Third Post', 'This is the content of the third post.', 'A brief description of the third post.', now(), now());

insert into comment( id, name,email,body,created_at,updated_at,post_id) values
(1, 'Alice', 'alice@gmail.com', 'Great post! Really enjoyed reading it.', now(), now(), 1),
(2, 'Bob', 'bob@gmail.com', 'Thanks for sharing this information.', now(), now(), 2),
(3, 'Charlie', 'charlie@gmail.com', 'Looking forward to more posts like this.', now(), now(), 3);

