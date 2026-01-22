.class final Lo3/f;
.super Lz2/a$a;
.source "SourceFile"


# direct methods
.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lz2/a$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final synthetic a(Landroid/content/Context;Landroid/os/Looper;Lb3/e;Ljava/lang/Object;La3/c;La3/h;)Lz2/a$f;
    .locals 6

    check-cast p4, Lz2/a$d$c;

    new-instance p4, Lo3/e0;

    move-object v0, p4

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p5

    move-object v5, p6

    invoke-direct/range {v0 .. v5}, Lo3/e0;-><init>(Landroid/content/Context;Landroid/os/Looper;Lb3/e;La3/c;La3/h;)V

    return-object p4
.end method
