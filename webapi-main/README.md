Kozan Jade
Dewadder Maxence
Delerue Clément 

# 1. First Step
Run `docker compose up -d`.

# 2. Initialize the Invocation List
Call `GET http://localhost:8081/invocation/init` from your browser or Postman for instance.

# 3. Open the webclient
Go to http://localhost:3000

# 4. Open the webclient
- You can either choose an existing account :

    Username : exempledutilisateur \
    Password : Exempledemotdepasse! 


- Or you can also create your own account by selecting *"Register"* ⇒ Enter credentials of your choice ⇒ Click again on *"Register"*

# 5. Enjoy ! :)
Congratulations ! You can now invoke monsters ! 

Here are the pull rates for each summon : 

| Rarity              | Number of monsters | Total drop rate | Drop rate for one particular monster |
|---------------------|--------------------|-----------------|--------------------------------------|
| Common **[C]**      | 7                  | 70%             | 10%                                  |
| Rare **[R]**        | 5                  | 25%             | 5%                                   |
| Super Rare **[SR]** | 3                  | 5%              | 1.67%                                |


# Overview

## User Authentication

- [x] Player can signup and login

## Player Profile

- [x] Player can see his own stats

## Monster Interaction

- [x] Player can invoke randomly a Monster
- [x] Player can see his own monsters
- [X] Player can delete one of his monsters
- [ ] Player can upgrade one of its monster's skills

## Invocations

- [x] All invocations are saved into a history
- [x] Failed invocations are managed by a CRON

## Combat

// TODO