.class final synthetic Lc5/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lj5/b;


# instance fields
.field private final a:Lc5/m;

.field private final b:Lc5/c;


# direct methods
.method private constructor <init>(Lc5/m;Lc5/c;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc5/i;->a:Lc5/m;

    iput-object p2, p0, Lc5/i;->b:Lc5/c;

    return-void
.end method

.method public static a(Lc5/m;Lc5/c;)Lj5/b;
    .locals 1

    new-instance v0, Lc5/i;

    invoke-direct {v0, p0, p1}, Lc5/i;-><init>(Lc5/m;Lc5/c;)V

    return-object v0
.end method


# virtual methods
.method public get()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lc5/i;->a:Lc5/m;

    iget-object v1, p0, Lc5/i;->b:Lc5/c;

    invoke-static {v0, v1}, Lc5/m;->j(Lc5/m;Lc5/c;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
