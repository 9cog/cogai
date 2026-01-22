.class final synthetic Lc5/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field private final e:Lc5/z;

.field private final f:Lj5/b;


# direct methods
.method private constructor <init>(Lc5/z;Lj5/b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc5/j;->e:Lc5/z;

    iput-object p2, p0, Lc5/j;->f:Lj5/b;

    return-void
.end method

.method public static a(Lc5/z;Lj5/b;)Ljava/lang/Runnable;
    .locals 1

    new-instance v0, Lc5/j;

    invoke-direct {v0, p0, p1}, Lc5/j;-><init>(Lc5/z;Lj5/b;)V

    return-object v0
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Lc5/j;->e:Lc5/z;

    iget-object v1, p0, Lc5/j;->f:Lj5/b;

    invoke-static {v0, v1}, Lc5/m;->k(Lc5/z;Lj5/b;)V

    return-void
.end method
