.class final synthetic Lc5/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field private final e:Lc5/v;

.field private final f:Lj5/b;


# direct methods
.method private constructor <init>(Lc5/v;Lj5/b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc5/k;->e:Lc5/v;

    iput-object p2, p0, Lc5/k;->f:Lj5/b;

    return-void
.end method

.method public static a(Lc5/v;Lj5/b;)Ljava/lang/Runnable;
    .locals 1

    new-instance v0, Lc5/k;

    invoke-direct {v0, p0, p1}, Lc5/k;-><init>(Lc5/v;Lj5/b;)V

    return-object v0
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Lc5/k;->e:Lc5/v;

    iget-object v1, p0, Lc5/k;->f:Lj5/b;

    invoke-static {v0, v1}, Lc5/m;->l(Lc5/v;Lj5/b;)V

    return-void
.end method
