## Student Information

First Name: Santosh 

Last Name: Kakkar

Student number: 500904843

## Assignment 1

### 1. Git log

```
Place here the results of the following command:
60cfb60x 2025-09-14     docs - added screenshots
0d433afx 2025-09-14     chore - change pom
73b4f84x 2025-09-14     docs - added screenshots
d100ebfx 2025-09-14     chore - backslash removed
2b75f37x 2025-09-14     chore - changed the pom for coverage in sonar and now also the gitlabci
291adc7x 2025-09-14     chore - changed the pom for coverage in sonar
d1b4a9ex 2025-09-12     test - removed an import
c58e8f6x 2025-09-12     test - removed duplicade code pointed out by SonarQube 
9655834x 2025-09-12     test - made the code look cleaner
b60537dx 2025-09-12     test - Fixed all my test to code checklist criteria also added screenshots
139a081x 2025-09-12     refactor - changed points given by SonarQube
f39562bx 2025-09-12     fix - gitlab-ci script all on one line
dcb4e39x 2025-09-12     chore - reorderd structure of gitlab-ci
1774a5ex 2025-09-12     chore - Sonar permission on branch fixed
efe2571x 2025-09-12     chore - .gitlab-ci change 17 to 21
ae040dfx 2025-09-12     chore - pom.xml changed 17 to 21
13469bdx 2025-09-12     chore - change of structure in build 
6c18297x 2025-09-12     chore - hva runner not responding
99598ffx 2025-09-12     chore - hva runner not responding
56dc7b5x 2025-09-12     chore - HVA runner added
eb54c03x 2025-09-12     chore - SonarQubetokens leak fixed
19095dax 2025-09-12     chore - SonarQubetokens added
3dfa334x 2025-09-12     chore - SonarQube setup
7f60931x 2025-09-12     Unversiond Files
2a9468ax 2025-09-12     feat - BSNVAlidator working and changes to main made
570898fx 2025-09-12     test - setup tests
81b9332x 2025-09-12     refactor - Initial commit

```

### 2. Sonarqube

A dated screenshot of the overview of the following  quality gates(https://docs.sonarqube.org/latest/user-guide/quality-gates/): Reliability, Security,Maintainability, Coverage and Duplications. Provide a short discussion of the results.

![](src/img/Scherm­afbeelding 2025-09-12 om 20.25.04.png)
![](src/img/Scherm­afbeelding 2025-09-12 om 20.25.47.png)
![](src/img/Scherm­afbeelding 2025-09-12 om 23.30.34.png)
![](src/img/Scherm­afbeelding 2025-09-12 om 21.35.40.png)
![](src/img/Scherm­afbeelding 2025-09-14 om 18.42.47.png)
![](src/img/Scherm­afbeelding 2025-09-14 om 18.43.04.png)

I saw alot of issues with the use of systemOutPrint so form now on i know that if you use logger it better.
I also leard that SounarQube can be very usefull because it also detects small coding mistakes for example
the private constructor i totally forgot about that.

I had 4 test classes that were duplicates. Sonar showed me a way to add the duplicate methodes all together.
I find it better for the code but in my opinion it looks more organized if you separate each test.

I found out that my covarege was 0% this was because of the main so i excluded it.
### 3. Test Driven Development

Your best test class code snippets with a rationale why the unit tests are “good” tests.  Provide a link to the Test class and the class under test in Git.

```java
// performance alle checks onder 1s
@Test
@DisplayName("Performance: alle validaties onder 1 seconde")
    void performance_underOneSecond() {
            // Arrange
            String[] samples = {
            "816088445", "236684589", "330979255",
            "816-088-445", "816 088 445",
            "1234567", "1234567890", "000000000",
            "12A45B789", "abc", "", "   "
            };
            // Act + Assert
            assertTimeout(Duration.ofSeconds(1), () -> {
            for (String s : samples) {
            BSNValidator.isValid(s);
            }
            });
            }
```

[link-to-your-class-under-test](src/main/java/org/example/BSNValidator.java)

[link-to-your-test-class](src/test/java/Test/BSNTest.java)

### 4. Code Reviews

Screenshots of the code reviews you have performed on code of another student as comments in Gitlab: Provide a link to the comments in Gitlab.

![](src/img/Scherm­afbeelding 2025-09-14 om 18.15.33.png)
![](src/img/Scherm­afbeelding 2025-09-14 om 18.14.45.png) 
![](src/img/Scherm­afbeelding 2025-09-14 om 18.16.22.png)

[link-to-comments-you-gave](https://gitlab.fdmci.hva.nl/se-specialization-25-26-semester-1/tse2/ryan-jay-takkenberg/bsn-test/-/merge_requests/4)

[link-of-the-comments-ryan-gave-on-my-code](https://gitlab.fdmci.hva.nl/se-specialization-25-26-semester-1/tse2/santosh-kakkar/bsnvalidatorapplication/-/merge_requests/1)


