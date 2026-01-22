.class public final Lghl;
.super Laij;
.source "PG"


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    const/16 v0, 0x27

    .line 2
    .line 3
    const/16 v1, 0x28

    .line 4
    .line 5
    invoke-direct {p0, v0, v1}, Laij;-><init>(II)V

    .line 6
    .line 7
    .line 8
    return-void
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
    const-string p0, "DELETE FROM app_info WHERE id NOT IN (SELECT MAX(id) FROM app_info GROUP BY `user_id`, `package_name`, `class_name`, `title`)"

    .line 2
    .line 3
    invoke-interface {p1, p0}, Lajm;->g(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "CREATE UNIQUE INDEX IF NOT EXISTS `index_app_info_user_id_package_name_class_name_title` ON `app_info` (`user_id`, `package_name`, `class_name`, `title`)"

    .line 7
    .line 8
    invoke-interface {p1, p0}, Lajm;->g(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
