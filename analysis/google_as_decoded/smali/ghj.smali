.class public final Lghj;
.super Laij;
.source "PG"


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x5

    .line 3
    invoke-direct {p0, v0, v1}, Laij;-><init>(II)V

    .line 4
    .line 5
    .line 6
    return-void
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method


# virtual methods
.method public final a(Lajm;)V
    .locals 0

    .line 1
    const-string p0, "CREATE TABLE IF NOT EXISTS `appaction` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `pkg_name` TEXT, `title` TEXT, `key_words` TEXT, `deep_link` TEXT)"

    .line 2
    .line 3
    invoke-interface {p1, p0}, Lajm;->g(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "CREATE TABLE IF NOT EXISTS `device_content` (`id` LONG, `uri` TEXT, `title` TEXT, `type` TEXT, `artist` TEXT, `album` TEXT, `metadata` TEXT, PRIMARY KEY(`id`))"

    .line 7
    .line 8
    invoke-interface {p1, p0}, Lajm;->g(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "CREATE TABLE IF NOT EXISTS `entity_info` (`mid` TEXT NOT NULL, `entity_title` TEXT, `type` TEXT, PRIMARY KEY(`mid`))"

    .line 12
    .line 13
    invoke-interface {p1, p0}, Lajm;->g(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "CREATE TABLE IF NOT EXISTS `chrome_tab` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `url` TEXT, `tab_text` TEXT)"

    .line 17
    .line 18
    invoke-interface {p1, p0}, Lajm;->g(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-void
    .line 22
    .line 23
    .line 24
    .line 25
.end method
