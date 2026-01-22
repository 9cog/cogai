.class public Ly4/b;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Ljava/lang/String;


# direct methods
.method private constructor <init>(Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Ly4/d;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    iput-object p1, p0, Ly4/b;->a:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>(Ly4/b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget-object p1, p1, Ly4/b;->a:Ljava/lang/String;

    iput-object p1, p0, Ly4/b;->a:Ljava/lang/String;

    return-void
.end method

.method synthetic constructor <init>(Ly4/b;Ly4/b$a;)V
    .locals 0

    invoke-direct {p0, p1}, Ly4/b;-><init>(Ly4/b;)V

    return-void
.end method

.method public static a(Ljava/lang/String;)Ly4/b;
    .locals 1

    new-instance v0, Ly4/b;

    invoke-direct {v0, p0}, Ly4/b;-><init>(Ljava/lang/String;)V

    return-object v0
.end method


# virtual methods
.method public b(Ljava/lang/String;)Ly4/b;
    .locals 1

    invoke-static {p1}, Ly4/d;->g(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Ly4/b$a;

    invoke-direct {v0, p0, p0, p1}, Ly4/b$a;-><init>(Ly4/b;Ly4/b;Ljava/lang/String;)V

    return-object v0
.end method
