.class final Lq3/r0;
.super Lq3/w0;
.source "SourceFile"


# instance fields
.field final synthetic i:Lq3/a1;


# direct methods
.method constructor <init>(Lq3/a1;)V
    .locals 1

    iput-object p1, p0, Lq3/r0;->i:Lq3/a1;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lq3/w0;-><init>(Lq3/a1;Lq3/v0;)V

    return-void
.end method


# virtual methods
.method final b(I)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lq3/r0;->i:Lq3/a1;

    iget-object v0, v0, Lq3/a1;->g:[Ljava/lang/Object;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    aget-object p1, v0, p1

    return-object p1
.end method
