.class public final Lghv;
.super Laij;
.source "PG"


# instance fields
.field private final c:Laii;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    const/16 v0, 0x2a

    .line 2
    .line 3
    const/16 v1, 0x2b

    .line 4
    .line 5
    invoke-direct {p0, v0, v1}, Laij;-><init>(II)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lghe;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-direct {v0, v1}, Lghe;-><init>(I)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lghv;->c:Laii;

    .line 15
    .line 16
    return-void
    .line 17
    .line 18
.end method


# virtual methods
.method public final b(Lbdx;)V
    .locals 1

    .line 1
    const-string v0, "DROP TABLE `photo`"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "CREATE TABLE IF NOT EXISTS `media` (`uri` TEXT NOT NULL, `thumbnail` BLOB, `type` TEXT, PRIMARY KEY(`uri`))"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lghv;->c:Laii;

    .line 12
    .line 13
    invoke-static {p0, p1}, Laaw;->g(Laii;Lbdx;)V

    .line 14
    .line 15
    .line 16
    return-void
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
