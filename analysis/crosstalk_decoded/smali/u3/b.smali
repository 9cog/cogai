.class final Lu3/b;
.super Lz2/a$a;
.source "SourceFile"


# direct methods
.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lz2/a$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final bridge synthetic b(Landroid/content/Context;Landroid/os/Looper;Lb3/e;Ljava/lang/Object;Lz2/f$a;Lz2/f$b;)Lz2/a$f;
    .locals 8

    check-cast p4, Lu3/a;

    new-instance p4, Lv3/a;

    invoke-static {p3}, Lv3/a;->j0(Lb3/e;)Landroid/os/Bundle;

    move-result-object v5

    const/4 v3, 0x1

    move-object v0, p4

    move-object v1, p1

    move-object v2, p2

    move-object v4, p3

    move-object v6, p5

    move-object v7, p6

    invoke-direct/range {v0 .. v7}, Lv3/a;-><init>(Landroid/content/Context;Landroid/os/Looper;ZLb3/e;Landroid/os/Bundle;Lz2/f$a;Lz2/f$b;)V

    return-object p4
.end method
