## spring-chat-test-task

API description:

1. auth/signup
```plaintext
curl --location 'http://localhost:9000/auth/signup' \
--header 'Content-Type: application/json' \
--data '{
    "username": "username",
    "password": "password"
}'
```

  
        Response: status code 200
        
2. auth/signin

```plaintext
curl --location 'http://localhost:9000/auth/signin' \
--header 'Content-Type: application/json' \
--data '{
    "username": "username",
    "password": "password"
}'
```

  
        Response: jwt token
```plaintext
{
    "access_token": "eyJhbGciOiJIUzI1NiJ9...."
}
```

3. chats/add

```plaintext
curl --header "Content-Type: application/json"
--header "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9...." 
--request POST 
--data '{"name": "chat_1", "users": ["", ""]}' 
http://localhost:9000/chats/add
```

  
        Response: new chat id
```plaintext
{
    "c4df0d7e-7431-48b6-9198-5c90800cebc6"
}
```

4. messages/add

```plaintext
curl --header "Content-Type: application/json"
--header "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9...." 
--request POST 
--data '{"chat": "", "text": "hi"}' 
http://localhost:9000/messages/add
```

  
        Response: status code 200

 5. chats/get

```plaintext
curl --header "Content-Type: application/json"
--header "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9...." 
--request POST 
http://localhost:9000/chats/get
```

  
        Response: users chat list
```plaintext
[
    {
        "id": "c4df0d7e-7431-48b6-9198-5c90800cebc6",
        "name": "chat_1",
        "createdAt": "2025-08-08T10:39:03.460137Z"
    },
    {
        "id": "e4c2ce0f-dc84-4536-ab82-1bb86cf9a4f2",
        "name": "chat_1",
        "createdAt": "2025-08-07T17:52:16.124332Z"
    }
]
```

6. messages/get

```plaintext
curl --header "Content-Type: application/json"
--header "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9...." 
--request POST 
--data '{"chat": ""}' 
http://localhost:9000/messages/get
```

  
        Response:
```plaintext
[
    {
        "id": "393e5af0-e2d2-4bf9-8877-9b9aed16da5f",
        "text": "hello",
        "createdAt": "2025-08-07T18:02:15.161643Z",
        "author": {
            "id": "022f12a1-d20d-4220-b8cf-29f115e266d7",
            "username": "username",
            "createdAt": "2025-07-14T15:32:11.944699Z"
        }
    }
]
```

7. messages/entry/count

```plaintext
curl --header "Content-Type: application/json"
--header "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9...." 
--request POST 
--data '{"chat": "", "text": "hi"}' 
http://localhost:9000/messages/entry/count
```

  
        Response: count of found messages
```
5
```

8.  osm/search

```plaintext
curl --location 'http://localhost:9000/osm/search?query=london' \
--header 'Authorization: Bearer eyJhbGciOiJIUzI1NiJ9....'
```

  
        Response:
```
[
    {
        "placeId": "258690922",
        "displayName": "London, Greater London, England, United Kingdom"
    },
    {
        "placeId": "259350544",
        "displayName": "City of London, Greater London, England, United Kingdom"
    },
    {
        "placeId": "396384903",
        "displayName": "London, Southwestern Ontario, Ontario, Canada"
    }
]
```

9.  users/setLocation

```plaintext
curl --location 'http://localhost:9000/users/setLocation' \
--header 'Content-Type: application/json' \
--header 'Authorization: Bearer eyJhbGciOiJIUzI1NiJ9....' \
--data '{ "placeId": "258690922"}'
```

  
        Response: status code 200

