.class final synthetic Lc5/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc5/g;


# instance fields
.field private final a:Ljava/lang/Object;


# direct methods
.method private constructor <init>(Ljava/lang/Object;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc5/b;->a:Ljava/lang/Object;

    return-void
.end method

.method public static b(Ljava/lang/Object;)Lc5/g;
    .locals 1

    new-instance v0, Lc5/b;

    invoke-direct {v0, p0}, Lc5/b;-><init>(Ljava/lang/Object;)V

    return-object v0
.end method


# virtual methods
.method public a(Lc5/d;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lc5/b;->a:Ljava/lang/Object;

    invoke-static {v0, p1}, Lc5/c;->k(Ljava/lang/Object;Lc5/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
