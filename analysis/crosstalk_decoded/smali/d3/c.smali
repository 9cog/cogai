.class final Ld3/c;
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
    .locals 7

    move-object v4, p4

    check-cast v4, Lb3/x;

    new-instance p4, Ld3/e;

    move-object v0, p4

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v5, p5

    move-object v6, p6

    invoke-direct/range {v0 .. v6}, Ld3/e;-><init>(Landroid/content/Context;Landroid/os/Looper;Lb3/e;Lb3/x;La3/c;La3/h;)V

    return-object p4
.end method
