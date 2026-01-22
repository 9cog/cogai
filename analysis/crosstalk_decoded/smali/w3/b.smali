.class public Lw3/b;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lw3/t;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lw3/t;

    invoke-direct {v0}, Lw3/t;-><init>()V

    iput-object v0, p0, Lw3/b;->a:Lw3/t;

    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    iget-object v0, p0, Lw3/b;->a:Lw3/t;

    invoke-virtual {v0}, Lw3/t;->c()V

    return-void
.end method

.method public b()Lw3/a;
    .locals 1

    iget-object v0, p0, Lw3/b;->a:Lw3/t;

    return-object v0
.end method
