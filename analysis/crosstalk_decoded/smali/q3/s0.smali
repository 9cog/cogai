.class final Lq3/s0;
.super Lq3/w0;
.source "SourceFile"


# instance fields
.field final synthetic i:Lq3/a1;


# direct methods
.method constructor <init>(Lq3/a1;)V
    .locals 1

    iput-object p1, p0, Lq3/s0;->i:Lq3/a1;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lq3/w0;-><init>(Lq3/a1;Lq3/v0;)V

    return-void
.end method


# virtual methods
.method final bridge synthetic b(I)Ljava/lang/Object;
    .locals 2

    new-instance v0, Lq3/y0;

    iget-object v1, p0, Lq3/s0;->i:Lq3/a1;

    invoke-direct {v0, v1, p1}, Lq3/y0;-><init>(Lq3/a1;I)V

    return-object v0
.end method
