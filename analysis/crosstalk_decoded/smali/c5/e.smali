.class final synthetic Lc5/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lj5/b;


# instance fields
.field private final a:Ljava/lang/String;


# direct methods
.method private constructor <init>(Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc5/e;->a:Ljava/lang/String;

    return-void
.end method

.method public static a(Ljava/lang/String;)Lj5/b;
    .locals 1

    new-instance v0, Lc5/e;

    invoke-direct {v0, p0}, Lc5/e;-><init>(Ljava/lang/String;)V

    return-object v0
.end method


# virtual methods
.method public get()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lc5/e;->a:Ljava/lang/String;

    invoke-static {v0}, Lc5/f;->d(Ljava/lang/String;)Lc5/h;

    move-result-object v0

    return-object v0
.end method
