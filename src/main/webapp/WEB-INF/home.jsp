<%--
    Document   : Home
    Created on : 13 oct. 2025, 10:51:09
    Author     : Tristan Regnier
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <title>Home SK'8</title>
    <%@include file="jspf/headContent.jspf" %>
</head>
<body>
<%@include file="jspf/header.jspf" %>
<main>
        <div>
            <img src="./assets/image/Wall.png" alt="skate>r" id="wallpaper">
            <div id="TextWelcome">
                <!-- <img id="fire" src="./assets/image/fire.png" alt="fire"> -->
                <h1>SK'8 - VIDEOBLOG</h1>
                <p>Bienvenue sur SK'8, le blog de skate. Retrouvez les meilleurs articles et videos de skate ! Partage
                    tes
                    vidéos, montre ton style, casse ta board s’il le faut — le spot est à toi.
                    Chaque rider peut poster ses tricks, les décrire et les soumettre aux votes de la communauté.
                    Les autres skaters votent, commentent, valident… ou descendent ton trick sans pitié.
                    À la fin du mois, seuls les plus chauds gardent leur place dans le Top 3.</p>
                <div class="trick-post">
                    <a class="btn btnghost" href="./newTrick.html">POSTER UN TRICK !</a>
                    <span class="form-help"> Tu dois être connecté pour poster un trick 🔥</span>
                </div>
            </div>
            <section class="month-video">
                <h2>ToP 3 VidEos dU mOis</h2>
                <div class="top3">
                    <!-- DEUXIEME VIDEO -->
                    <article class="videoCard notFirst">
                        <div class="crown">
                            <img src="./assets/image/Crown.png" alt="crown">
                            <span class="rank">2#</span>
                        </div>
                        <div class="player">
                            <iframe src="https://www.youtube.com/embed/Q_5yQ-5zLXM" title="Skate video" width="560"
                                height="315" frameborder="0"
                                allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share"
                                referrerpolicy="strict-origin-when-cross-origin" allowfullscreen></iframe>
                        </div>
                        <div class="videoInfo">
                            <h3 class="title">SuperTricks - Holy no grind</h3>
                            <p class="author">Joe Jordison</p>
                        </div>
                        <div class="actions">
                            <button>👍<span>0</span></button>
                            <button>👎<span>0</span></button>
                            <span>8.3</span><span>/ 10</span>
                        </div>

                        <div class="likebar">
                            <div class="likebar-fill"></div>
                        </div>

                    </article>

                    <!-- PREMIERE VIDEO -->
                    <article class="videoCard">
                        <div class="crown">
                            <img src="./assets/image/Crown.png" alt="crown">
                            <span class="rank">1#</span>
                        </div>
                        <div class="player">
                            <iframe src="https://www.youtube.com/embed/04aoOravwhE" title="Skate video" width="560"
                                height="315" frameborder="0"
                                allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share"
                                referrerpolicy="strict-origin-when-cross-origin" allowfullscreen></iframe>
                        </div>
                        <div class="videoInfo">
                            <h3 class="title">SuperTricks - Holy no grind</h3>
                            <p class="author">Joe Jordison</p>
                        </div>
                        <div class="actions">
                            <button>👍 <span>0</span></button>
                            <button>👎 <span>0</span></button>
                            <span>9.8</span><span>/ 10</span>
                        </div>
                        <div class="likebar">
                            <div class="likebar-fill"></div>
                        </div>
                    </article>

                    <!-- TROISIEME VIDEO -->
                    <article class="videoCard notFirst">
                        <div class="crown">
                            <img src="./assets/image/Crown.png" alt="crown">
                            <span class="rank">3#</span>
                        </div>
                        <div class="player">
                            <iframe src="https://www.youtube.com/embed/aiJLTpF2i9k" title="Skate video" width="560"
                                height="315" frameborder="0"
                                allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share"
                                referrerpolicy="strict-origin-when-cross-origin" allowfullscreen></iframe>
                        </div>
                        <div class="videoInfo">
                            <h3 class="title">SuperTricks - Holy no grind</h3>
                            <p class="author">Joe Jordison</p>
                        </div>
                        <div class="actions">
                            <button>👍 <span>0</span></button>
                            <button>👎 <span>0</span></button>
                            <span>7.7</span><span>/ 10</span>
                        </div>
                        <div class="likebar">
                            <div class="likebar-fill"></div>
                        </div>
                    </article>
                </div>
            </section>

            <!-- Les autres articles -->
            <section class="lastArticleTitle">
                <h2>DErnIers TriCKs :</h2>
                <div class="lastArticles">
                    <article class="articleItem">
                        <div>
                            <div class="player">
                                <iframe src="https://www.youtube.com/embed/aiJLTpF2i9k" title="Skate video" width="560"
                                    height="315" frameborder="0"
                                    allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share"
                                    referrerpolicy="strict-origin-when-cross-origin" allowfullscreen></iframe>
                            </div>

                            <div class="actions">
                                <button>👍 <span>0</span></button>
                                <button>👎 <span>0</span></button>
                                <!-- Valeur a calculer en java -->
                                <span>8</span><span>/ 10</span>
                            </div>
                            <div class="likebar">
                                <div class="likebar-fill"></div>
                            </div>
                        </div>
                        <div>
                            <div class="articleItemDescription">
                                <h3 class="title">SuperTricks - Holy no grind</h3>
                                <a href="lienVersLaPageDuProfil">
                                    <p class="author">Corey Tailor</p>
                                </a>
                                <p>Lorem ipsum dolor sit amet consectetur, adipisicing elit. Facilis iure eius
                                    voluptates labore
                                    magni quia et omnis cum commodi officiis ullam quas impedit, voluptatibus magnam
                                    odit
                                    consequuntur officia. Iure, pariatur.Lorem ipsum dolor sit amet consectetur,
                                    adipisicing
                                    elit. Facilis iure eius voluptates labore magni quia et omnis cum commodi officiis
                                    ullam
                                    quas impedit, voluptatibus magnam odit consequuntur officia. Iure, pariatur.Lorem
                                    ipsum
                                    dolor sit amet consectetur, adipisicing elit. Facilis iure eius voluptates labore
                                    magni quia
                                    et omnis cum commodi officiis ullam quas impedit, voluptatibus magnam odit
                                    consequuntur
                                    officia. Iure, pariatur.</p>
                                <a class="btn btnprimary articleItemButton" href="lienVersLaPageDuTrick">VOIR PLUS !</a>
                            </div>
                        </div>
                    </article>
                    <article class="articleItem">
                        <div>
                            <div class="player">
                                <iframe src="https://www.youtube.com/embed/aiJLTpF2i9k" title="Skate video" width="560"
                                    height="315" frameborder="0"
                                    allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share"
                                    referrerpolicy="strict-origin-when-cross-origin" allowfullscreen></iframe>
                            </div>

                            <div class="actions">
                                <button>👍 <span>0</span></button>
                                <button>👎 <span>0</span></button>
                                <!-- Valeur a calculer en java -->
                                <span>8</span><span>/ 10</span>
                            </div>
                            <div class="likebar">
                                <div class="likebar-fill"></div>
                            </div>
                        </div>
                        <div>
                            <div class="articleItemDescription">
                                <h3 class="title">SuperTricks - Holy no grind</h3>
                                <a href="lienVersLaPageDuProfil">
                                    <p class="author">Corey Tailor</p>
                                </a>
                                <p>Lorem ipsum dolor sit amet consectetur, adipisicing elit. Facilis iure eius
                                    voluptates labore
                                    magni quia et omnis cum commodi officiis ullam quas impedit, voluptatibus magnam
                                    odit
                                    consequuntur officia. Iure, pariatur.Lorem ipsum dolor sit amet consectetur,
                                    adipisicing
                                    elit. Facilis iure eius voluptates labore magni quia et omnis cum commodi officiis
                                    ullam
                                    quas impedit, voluptatibus magnam odit consequuntur officia. Iure, pariatur.Lorem
                                    ipsum
                                    dolor sit amet consectetur, adipisicing elit. Facilis iure eius voluptates labore
                                    magni quia
                                    et omnis cum commodi officiis ullam quas impedit, voluptatibus magnam odit
                                    consequuntur
                                    officia. Iure, pariatur.</p>
                                <a class="btn btnprimary articleItemButton" href="lienVersLaPageDuTrick">VOIR PLUS !</a>
                            </div>
                        </div>
                    </article>
                    <article class="articleItem">
                        <div>
                            <div class="player">
                                <iframe src="https://www.youtube.com/embed/aiJLTpF2i9k" title="Skate video" width="560"
                                    height="315" frameborder="0"
                                    allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share"
                                    referrerpolicy="strict-origin-when-cross-origin" allowfullscreen></iframe>
                            </div>

                            <div class="actions">
                                <button>👍 <span>0</span></button>
                                <button>👎 <span>0</span></button>
                                <!-- Valeur a calculer en java -->
                                <span>8</span><span>/ 10</span>
                            </div>
                            <div class="likebar">
                                <div class="likebar-fill"></div>
                            </div>
                        </div>
                        <div>
                            <div class="articleItemDescription">
                                <h3 class="title">SuperTricks - Holy no grind</h3>
                                <a href="lienVersLaPageDuProfil">
                                    <p class="author">Corey Tailor</p>
                                </a>
                                <p>Lorem ipsum dolor sit amet consectetur, adipisicing elit. Facilis iure eius
                                    voluptates labore
                                    magni quia et omnis cum commodi officiis ullam quas impedit, voluptatibus magnam
                                    odit
                                    consequuntur officia. Iure, pariatur.Lorem ipsum dolor sit amet consectetur,
                                    adipisicing
                                    elit. Facilis iure eius voluptates labore magni quia et omnis cum commodi officiis
                                    ullam
                                    quas impedit, voluptatibus magnam odit consequuntur officia. Iure, pariatur.Lorem
                                    ipsum
                                    dolor sit amet consectetur, adipisicing elit. Facilis iure eius voluptates labore
                                    magni quia
                                    et omnis cum commodi officiis ullam quas impedit, voluptatibus magnam odit
                                    consequuntur
                                    officia. Iure, pariatur.</p>
                                <a class="btn btnprimary articleItemButton" href="lienVersLaPageDuTrick">VOIR PLUS !</a>
                            </div>
                        </div>
                    </article>
                </div>
            </section>
<%@include file="jspf/footer.jspf" %>
</body>